package org.fourthline.cling.support.model.dlna;

public enum DLNAOperations {
    NONE(0),
    RANGE(1),
    TIMESEEK(16);
    
    private int code;

    private DLNAOperations(int i) {
        this.code = i;
    }

    public int getCode() {
        return this.code;
    }

    public static DLNAOperations valueOf(int i) {
        for (DLNAOperations dLNAOperations : values()) {
            if (dLNAOperations.getCode() == i) {
                return dLNAOperations;
            }
        }
        return 0;
    }
}
