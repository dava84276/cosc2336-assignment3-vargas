package edu.epcc.cosc2336.impl;

import java.util.ArrayList;

import edu.epcc.cosc2336.ds.CallQueue;
import edu.epcc.cosc2336.model.Call;
/**
 * TODO (Part B3): implement a binary max-heap of Call.
 *
 * Priority rules (highest first):
 *   - higher severity wins;
 *   - equal severity: earlier arrival time wins.
 *   The arrival time is stored as "HH:MM:SS" — plain String compare works.
 *
 * Suggested fields:
 *   private final ArrayList<Call> heap = new ArrayList<>();
 *     (index 0 is the root)
 *
 * Suggested private helpers:
 *   int parent(int i)   { return (i - 1) / 2; }
 *   int left(int i)     { return 2 * i + 1; }
 *   int right(int i)    { return 2 * i + 2; }
 *   void siftUp(int i)
 *   void siftDown(int i)
 *   int compare(Call a, Call b)   // returns positive if 'a' has higher priority
 *
 * Testing hints (Part C1):
 *   - pop() on an empty queue should throw (document which exception).
 *   - Equal-severity calls must come out in arrival order.
 *   - Push 10,000 random calls; pop them all; the sequence must be
 *     non-increasing in priority.
 */
public class CallQueueImpl implements CallQueue {
    private final ArrayList<Call> heap = new ArrayList<>(); 

    @Override
    public void push(Call call) {
        heap.add(call); 
        siftUp(heap.size() - 1); 
    }

    @Override
    public Call pop() {
        if(heap.isEmpty()){
            throw new IllegalStateException("Queue is empty");
        }
        Call result = heap.get(0);
        Call last = heap.remove(heap.size() - 1);
        if(heap.isEmpty()){
            return result;
        } else {
            heap.set(0, last);
            siftDown(0);
            return result;
        }
    }

    @Override
    public Call peek() {
        if(heap.isEmpty()){
            throw new IllegalStateException("Queue is empty");
        }
        return heap.get(0);
    }

    @Override
    public int size() {
         return heap.size();
        }
        
    @Override
    public boolean empty() {
        if(heap.isEmpty()){
            return true;
        } else {
            return false;
    }
    }

    private int parent(int i){
        return (i-1)/2;
    }
    private int left(int i){
        return 2*i+1;
    }
    private int right(int i){
        return 2*i+2;
    }
    private int compare(Call a, Call b){
        if(a.getSeverity() != b.getSeverity()){
            return a.getSeverity() - b.getSeverity();
        } else {
            return b.getArrivalTime().compareTo(a.getArrivalTime());
        }
    }
    private void siftUp(int i){
        while(i > 0 && compare(heap.get(i), heap.get(parent(i))) > 0){ 
            Call temp = heap.get(i);
            heap.set(i, heap.get(parent(i)));
            heap.set(parent(i), temp);
            i = parent(i);
        }
    }
    private void siftDown(int i){
        int maxIndex = i;
        int l = left(i);
        if (l < heap.size() && compare(heap.get(l), heap.get(maxIndex)) > 0){
            maxIndex = l;
        }
        int r = right(i);
        if (r < heap.size() && compare(heap.get(r), heap.get(maxIndex))> 0){
            maxIndex = r;
        }
        if (i != maxIndex){
            Call temp = heap.get(i);
            heap.set(i, heap.get(maxIndex));
            heap.set(maxIndex, temp);
            siftDown(maxIndex);
        
        }

    }
}
