package com.mp4parser.iso23001.part7;

import com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair;

abstract class CencSampleAuxiliaryDataFormat$AbstractPair implements Pair {
    final /* synthetic */ CencSampleAuxiliaryDataFormat this$0;

    private CencSampleAuxiliaryDataFormat$AbstractPair(CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat) {
        this.this$0 = cencSampleAuxiliaryDataFormat;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (getClass() == obj.getClass()) {
                Pair pair = (Pair) obj;
                return clear() == pair.clear() && encrypted() == pair.encrypted();
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("P(");
        stringBuilder.append(clear());
        stringBuilder.append("|");
        stringBuilder.append(encrypted());
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
