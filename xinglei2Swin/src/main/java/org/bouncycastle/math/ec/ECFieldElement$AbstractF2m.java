package org.bouncycastle.math.ec;

import org.bouncycastle.util.Integers;

public abstract class ECFieldElement$AbstractF2m extends ECFieldElement {
    public ECFieldElement halfTrace() {
        int fieldSize = getFieldSize();
        if ((fieldSize & 1) != 0) {
            fieldSize = (fieldSize + 1) >>> 1;
            int numberOfLeadingZeros = 31 - Integers.numberOfLeadingZeros(fieldSize);
            int i = 1;
            ECFieldElement eCFieldElement = this;
            while (numberOfLeadingZeros > 0) {
                eCFieldElement = eCFieldElement.squarePow(i << 1).add(eCFieldElement);
                numberOfLeadingZeros--;
                i = fieldSize >>> numberOfLeadingZeros;
                if ((i & 1) != 0) {
                    eCFieldElement = eCFieldElement.squarePow(2).add(this);
                }
            }
            return eCFieldElement;
        }
        throw new IllegalStateException("Half-trace only defined for odd m");
    }

    public boolean hasFastTrace() {
        return false;
    }

    public int trace() {
        int fieldSize = getFieldSize();
        int numberOfLeadingZeros = 31 - Integers.numberOfLeadingZeros(fieldSize);
        int i = 1;
        ECFieldElement eCFieldElement = this;
        while (numberOfLeadingZeros > 0) {
            eCFieldElement = eCFieldElement.squarePow(i).add(eCFieldElement);
            numberOfLeadingZeros--;
            i = fieldSize >>> numberOfLeadingZeros;
            if ((i & 1) != 0) {
                eCFieldElement = eCFieldElement.square().add(this);
            }
        }
        if (eCFieldElement.isZero()) {
            return 0;
        }
        if (eCFieldElement.isOne()) {
            return 1;
        }
        throw new IllegalStateException("Internal error in trace calculation");
    }
}
