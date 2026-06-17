package com.example;

import java.util.LinkedList;

public class HashMapChaining implements Map {
private LinkedList<MapNode>[] buckets;
private int size;
private int capacity;

@SuppressWarnings("unchecked")
public HashMapChaining(int initialCapacity) {
this.capacity = initialCapacity;
this.buckets = new LinkedList[capacity];
this.size = 0;

// Initialize each bucket with an empty LinkedList
for (int i = 0; i < capacity; i++) {
buckets[i] = new LinkedList<>();
}
}

/**
* Hash function - use simple division method
*/
private int hash(String key) {
return Math.abs(key.hashCode()) % capacity;
}

@Override
public Object put(String key, Object data) {


int index = hash(key);
LinkedList<MapNode> list = buckets[index];

for (int i = 0; i < list.size(); i++) {
MapNode node = list.get(i);

if (node.getKey().equals(key)) {
Object old = node.getData();
node.setData(data);
return old;
}
}

list.add(new MapNode(key, data));
size++;

return null;
}

@Override
public Object get(String key) {


int index = hash(key);
LinkedList<MapNode> list = buckets[index];

for (int i = 0; i < list.size(); i++) {
MapNode node = list.get(i);

if (node.getKey().equals(key)) {
return node.getData();
}
}

return null;
}

@Override
public boolean containsKey(String key) {


int index = hash(key);
LinkedList<MapNode> list = buckets[index];

for (int i = 0; i < list.size(); i++) {
if (list.get(i).getKey().equals(key)) {
return true;
}
}

return false;
}

@Override
public Object remove(String key) {


int index = hash(key);
LinkedList<MapNode> list = buckets[index];

for (int i = 0; i < list.size(); i++) {
MapNode node = list.get(i);

if (node.getKey().equals(key)) {
Object value = node.getData();
list.remove(i);
size--;
return value;
}
}

return null;
}

@Override
public int size() {
return size;
}

@Override
public void print() {
System.out.println("\n=== HashMap Contents ===");
for (int i = 0; i < capacity; i++) {
if (!buckets[i].isEmpty()) {
System.out.print("Bucket " + i + ": ");
for (MapNode node : buckets[i]) {
System.out.print("[" + node.getKey() + ":" + node.getData() + "] ");
}
System.out.println();
}
}
System.out.println("Total entries: " + size);
System.out.println("Load factor: " + String.format("%.2f", (double)size / capacity));
}

/**
* Display collision statistics
*/
public void printCollisionStats() {

int emptyBuckets = 0;
int maxChainLength = 0;
int totalCollisions = 0;
int nonEmpty = 0;

for (int i = 0; i < capacity; i++) {

int len = buckets[i].size();

if (len == 0) {
emptyBuckets++;
} else {
nonEmpty++;
if (len > maxChainLength) {
maxChainLength = len;
}
if (len > 1) {
totalCollisions += (len - 1);
}
}
}

double avg = 0;
if (nonEmpty > 0) {
avg = (double) size / nonEmpty;
}

System.out.println("Empty Buckets: " + emptyBuckets);
System.out.println("Max Chain Length: " + maxChainLength);
System.out.println("Total Collisions: " + totalCollisions);
System.out.println("Average Chain Length: " + String.format("%.2f", avg));
}
}