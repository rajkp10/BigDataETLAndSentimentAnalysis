package org.example.compare;

import scala.Tuple2;

import java.io.Serializable;
import java.util.Comparator;

public class TupleComparator implements Serializable, Comparator<Tuple2<String, Integer>> {
    /**
     * compare method to compare two tuples
     * @param o1 the first object to be compared.
     * @param o2 the second object to be compared.
     * @return integer
     */
    @Override
    public int compare(Tuple2<String, Integer> o1, Tuple2<String, Integer> o2) {
        return o1._2().compareTo(o2._2());
    }
}
