package edu.epcc.cosc2336.impl;
import java.util.ArrayList;

import edu.epcc.cosc2336.ds.UnitTable;
import edu.epcc.cosc2336.model.Unit;
import edu.epcc.cosc2336.model.UnitStatus;

/**
 * TODO (Part B3): implement a hash table from scratch.
 *
 * Requirements:
 *   - Key is the unit ID (String).
 *   - Average O(1) insert, find, update, remove.
 *   - Document (right here in this comment) the hash function you chose
 *     and the collision strategy. Separate chaining with a linked list of
 *     entries is a reasonable choice.
 *   - Resize when loadFactor() exceeds 0.75 (typically: double the bucket
 *     count, rehash every entry).
 *   - all() iterates every currently-stored Unit (order does not matter).
 *
 * Suggested fields:
 *   private Entry[] buckets;   // Entry = { String key, Unit value, Entry next }
 *   private int size;          // number of live entries
 *
 * Testing hints (Part C1):
 *   - find() on a missing ID must return null (not throw).
 *   - update-then-find must reflect the new status.
 *   - After enough inserts to trigger a resize, all previous keys must
 *     still be findable and loadFactor() must drop back below 0.75.
 *   - You can force collisions by inserting keys you know hash to the same
 *     bucket, then verify all of them are retrievable.
 */
public class UnitTableImpl implements UnitTable {
    private static class Entry {
        String key;
        Unit value;
        Entry next;
    }
    private Entry[] buckets;
    private int size;

    public UnitTableImpl() {
        buckets = new Entry[16];
        size = 0;
    }

    private int hash(String key) {
        int hashValue = key.hashCode();
        return Math.floorMod(hashValue, buckets.length);
    }


    @Override
    public void insert(String id, Unit unit) {
        int index = hash(id);
        Entry newEntry = new Entry();
        Entry current = buckets[index];

        while(current != null) {
            if (current.key.equals(id)) {
                return;
            }
            current = current.next;
        }
        newEntry.key = id;
        newEntry.value = unit;
        newEntry.next = buckets[index];
        buckets[index] = newEntry;
        size++;
        if(loadFactor() > 0.75) {
            Entry[] newBuckets = new Entry[buckets.length * 2];
            for(int i = 0; i < buckets.length; i++) {
                Entry e = buckets[i];
                while (e!= null) {
                    int newIndex = Math.floorMod(e.key.hashCode(), newBuckets.length);
                    Entry next = e.next;
                    e.next = newBuckets[newIndex];
                    newBuckets[newIndex] = e;
                    e = next;
                }
            }
            buckets = newBuckets;
        }


        
    }

    @Override
    public Unit find(String id) {
        int index = hash(id);
        Entry e = buckets[index];
        while(e!= null) {
            if (e.key.equals(id)) return e.value;
            e = e.next;
        }
        return null;
    }

    @Override
    public void updateStatus(String id, UnitStatus status) {
        Unit u = find(id);
        if (u != null) u.setStatus(status);
    }

    @Override
    public void remove(String id) {
        int index = hash(id);
        Entry current = buckets[index];
        Entry prev = null;
        while(current != null) {
            if (current.key.equals(id)) {
                if(prev == null) {
                    buckets[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return;
            }
            prev = current;
            current = current.next;
        }
    }

    @Override
    public double loadFactor() {
        return (double)size / buckets.length;
        
    }

    @Override
    public Iterable<Unit> all() {
        ArrayList<Unit> all = new ArrayList<>();
        for(Entry e : buckets) {
            while(e != null) {
                all.add(e.value);
                e = e.next;
            }
        }
        return all;

}}