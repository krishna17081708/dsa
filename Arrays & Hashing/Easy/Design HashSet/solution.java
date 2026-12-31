class MyHashSet {
    int val[]=new int[1000001];
    // int j=0;
    public MyHashSet() {
        
    }
    
    public void add(int key) {
        // for(int i=0;i<j;i++){
        //     if(val[i]==key) return;
        // }
        // val[j]=key;
        // j++;
        if(val[key]==1) return;
        val[key]=1;
    }
    
    public void remove(int key) {
        // for(int i=0;i<j;i++){
        //     if(val[i]==key){
        //         for(int k=i;k<j-1;k++){
        //             val[k]=val[k+1];
        //         }
        //         j--;
        //         break;
        //     }
        // }
        if(val[key]==1)
        val[key]=0;
    }
    
    public boolean contains(int key) {
        // for(int i=0;i<j;i++){
        //     if(val[i]==key){
        //         return true;
        //     }
        // }
        // return false;
        if(val[key]==1)
        return true;
        else
        return false;
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */