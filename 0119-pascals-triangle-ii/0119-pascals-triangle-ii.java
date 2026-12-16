class Solution {
    public List<Integer> getRow(int rowIndex) {
        ArrayList<Long>list=new ArrayList<>();
        long ans=1;
        list.add(ans);

        for(int i=1; i<rowIndex+1; i++){
            ans=ans*(rowIndex+1-i);
            ans=ans/i;
            list.add(ans);
        }
        List<Integer> mutableIntList = list.stream()
                                       .map(Long::intValue)
                                       .collect(Collectors.toList());
        return mutableIntList;
        
        
    }
}