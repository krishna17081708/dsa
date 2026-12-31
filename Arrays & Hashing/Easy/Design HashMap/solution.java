class MyHashMap {
    int val[]= new int[1000001];
    
    public MyHashMap() {
        Arrays.fill(val,-1);
    }
    
    public void put(int key, int value) {
        if(key!=-1) val[key]=value;
        else
        val[key]=value;
    }
    
    public int get(int key) {
        if(key==-1) return -1;
        else
        return val[key];
    }
    
    public void remove(int key) {
        if(key!=-1){
            val[key]=-1;
        }
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */