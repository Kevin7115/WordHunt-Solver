package com.kevin.word_hunt;

import java.util.List;
import java.util.ArrayList;

public class Sorter {
    private List<String> merge(List<String> left, List<String> right){
        List<String> list = new ArrayList<String>();
        int l_ind = 0; int r_ind = 0;

        while(l_ind < left.size() && r_ind < right.size()){
            String lstr = left.get(l_ind);
            String rstr = right.get(r_ind);

            if(lstr.length() <= rstr.length()){
                list.add(lstr);
                l_ind++;
            } else {
                list.add(rstr);
                r_ind++;
            }
        }

        while(l_ind < left.size()){
            list.add(left.get(l_ind));
            l_ind++;
        }

        while(r_ind < right.size()){
            list.add(right.get(r_ind));
            r_ind++;
        }

        // System.out.println("Final " + list);
        return list;
    }

    public List<String> mergeSort(List<String> list){
        int len = list.size();
        if(len == 1){
            return list;
        }

        int midpoint = len / 2;

        List<String> left = new ArrayList<String>(list.subList(0, midpoint));
        List<String> right = new ArrayList<String>(list.subList(midpoint, len));

        left = this.mergeSort(left);
        right = this.mergeSort(right);

        return this.merge(left, right);
    }
}
