package org.fourthline.cling.support.model;

import java.util.HashMap;
import java.util.Map;
import org.fourthline.cling.model.ModelUtil;

public enum StorageMedium {
    UNKNOWN,
    DV,
    MINI_DV("MINI-DV"),
    VHS,
    W_VHS("W-VHS"),
    S_VHS("S-VHS"),
    D_VHS("D-VHS"),
    VHSC,
    VIDEO8,
    HI8,
    CD_ROM("CD-ROM"),
    CD_DA("CD-DA"),
    CD_R("CD-R"),
    CD_RW("CD-RW"),
    VIDEO_CD("VIDEO-CD"),
    SACD,
    MD_AUDIO("M-AUDIO"),
    MD_PICTURE("MD-PICTURE"),
    DVD_ROM("DVD-ROM"),
    DVD_VIDEO("DVD-VIDEO"),
    DVD_R("DVD-R"),
    DVD_PLUS_RW("DVD+RW"),
    DVD_MINUS_RW("DVD-RW"),
    DVD_RAM("DVD-RAM"),
    DVD_AUDIO("DVD-AUDIO"),
    DAT,
    LD,
    HDD,
    MICRO_MV("MICRO_MV"),
    NETWORK,
    NONE,
    NOT_IMPLEMENTED,
    VENDOR_SPECIFIC;
    
    private static Map<String, StorageMedium> byProtocolString;
    private String protocolString;

    static {
        byProtocolString = new HashMap<String, StorageMedium>() {
            {
                for (StorageMedium storageMedium : StorageMedium.values()) {
                    put(storageMedium.protocolString, storageMedium);
                }
            }
        };
    }

    private StorageMedium(String str) {
        if (str == null) {
            str = name();
        }
        this.protocolString = str;
    }

    public String toString() {
        return this.protocolString;
    }

    public static StorageMedium valueOrExceptionOf(String str) {
        StorageMedium storageMedium = (StorageMedium) byProtocolString.get(str);
        if (storageMedium != null) {
            return storageMedium;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid storage medium string: ");
        stringBuilder.append(str);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public static StorageMedium valueOrVendorSpecificOf(String str) {
        StorageMedium storageMedium = (StorageMedium) byProtocolString.get(str);
        return storageMedium != null ? storageMedium : VENDOR_SPECIFIC;
    }

    public static StorageMedium[] valueOfCommaSeparatedList(String str) {
        str = ModelUtil.fromCommaSeparatedList(str);
        int i = 0;
        if (str == null) {
            return new StorageMedium[0];
        }
        StorageMedium[] storageMediumArr = new StorageMedium[str.length];
        while (i < str.length) {
            storageMediumArr[i] = valueOrVendorSpecificOf(str[i]);
            i++;
        }
        return storageMediumArr;
    }
}
