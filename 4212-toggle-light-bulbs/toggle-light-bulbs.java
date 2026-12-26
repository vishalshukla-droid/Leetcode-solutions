class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> list = new ArrayList<>();
       for(int i=0;i<bulbs.size();i++){
        if(list.contains(bulbs.get(i))){
            list.remove(Integer.valueOf(bulbs.get(i)));
        }
        else{
            list.add(bulbs.get(i));
        }
       }
       Collections.sort(list);
       return list;

        
    }
}