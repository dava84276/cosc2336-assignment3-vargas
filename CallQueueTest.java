package edu.epcc.cosc2336;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import edu.epcc.cosc2336.impl.CallQueueImpl;
import edu.epcc.cosc2336.model.Call;
public class CallQueueTest {


    @Test
    public void testEmptyPop() {
        CallQueueImpl callQueue = new CallQueueImpl();

        assertThrows(IllegalStateException.class, () -> callQueue.pop());
    }

    @Test
    public void testPriorityorder(){

        CallQueueImpl callQueue = new CallQueueImpl();

        Call c1 = new Call("C-001", "08:00:00", 5 , 4);
        Call c2 = new Call("C-002", "02:00:00", 3 , 2);
        Call c3 = new Call("C-003", "04:00:00", 1, 1);

        callQueue.push(c1);
        callQueue.push(c2);
        callQueue.push(c3);

        assertEquals(c1, callQueue.pop());
        assertEquals(c2, callQueue.pop());
        assertEquals(c3, callQueue.pop());
    }

    @Test
    public void testQueueCompare() {
        CallQueueImpl callQueue = new CallQueueImpl();

        Call c1 = new Call("C-001", "10:00:00", 5, 2);
        Call c2 = new Call("C-002", "05:00:00", 5, 4);

        callQueue.push(c1);
        callQueue.push(c2);

        assertEquals(c2, callQueue.pop());
        assertEquals(c1, callQueue.pop());
    }

    @Test
    public void testQueueRandom() {
        CallQueueImpl callQueue = new CallQueueImpl();
        Random rand = new Random();

        for (int i = 0; i < 10000; i++) {
            int randomSeverity = rand.nextInt(5) +1;
            //create unique call ID using i
            String callId = "C-" + i;
            int randomTime = rand.nextInt(24 * 60 * 60); 
            Call call = new Call(callId, "00:00:00", randomSeverity, randomTime);
            int hours = randomTime/3600;
            int minutes = (randomTime % 3600) /60;
            int seconds = randomTime % 60;
            String timeString = String.format("%02d:%02d:%02d", hours, minutes, seconds);
            int localNode = rand.nextInt(500);
            Call callWithTime = new Call(callId, timeString, randomSeverity, localNode);
            callQueue.push(callWithTime);
        }
        assertEquals(10000, callQueue.size());
        Call previousCall = null;
        while (callQueue.size() > 0) {
            Call currentCall = callQueue.pop();
            if (previousCall != null) {
                assertEquals(true, currentCall.getSeverity() <= previousCall.getSeverity());
                if (currentCall.getSeverity() == previousCall.getSeverity()) {
                    assertEquals(true, currentCall.getArrivalTime().compareTo(previousCall.getArrivalTime()) >= 0);

                }
            }
            previousCall = currentCall;
        }
    }
}
