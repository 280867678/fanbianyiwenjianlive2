package com.tencent.imsdk.ext.group;

/* loaded from: classes.dex */
public enum ModifyGroupFlag {
    kModifyGroupNone(0),
    kModifyGroupName(1),
    kModifyGroupNotification(2),
    kModifyGroupIntroduction(4),
    kModifyGroupFaceUrl(8),
    kModifyGroupAddOption(16),
    kModifyGroupMaxMmeberNum(32),
    kModifyGroupVisible(64),
    kModifyGroupSearchable(128),
    kModifyGroupAllShutup(256);
    
    private final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static ModifyGroupFlag swigToEnum(int i) {
        ModifyGroupFlag[] modifyGroupFlagArr = (ModifyGroupFlag[]) ModifyGroupFlag.class.getEnumConstants();
        if (i < modifyGroupFlagArr.length && i >= 0 && modifyGroupFlagArr[i].swigValue == i) {
            return modifyGroupFlagArr[i];
        }
        for (ModifyGroupFlag modifyGroupFlag : modifyGroupFlagArr) {
            if (modifyGroupFlag.swigValue == i) {
                return modifyGroupFlag;
            }
        }
        throw new IllegalArgumentException("No enum " + ModifyGroupFlag.class + " with value " + i);
    }

    ModifyGroupFlag() {
        this.swigValue = SwigNext.access$008();
    }

    ModifyGroupFlag(int i) {
        this.swigValue = i;
        int unused = SwigNext.next = i + 1;
    }

    ModifyGroupFlag(ModifyGroupFlag modifyGroupFlag) {
        this.swigValue = modifyGroupFlag.swigValue;
        int unused = SwigNext.next = this.swigValue + 1;
    }

    /* loaded from: classes.dex */
    private static class SwigNext {
        private static int next;

        static /* synthetic */ int access$008() {
            int i = next;
            next = i + 1;
            return i;
        }

        private SwigNext() {
        }
    }
}
