package com.slzhibo.library.utils.tinypinyin;

import android.content.Context;

public final class CnCityDict extends AndroidAssetDict {
    static volatile CnCityDict singleton;

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.utils.tinypinyin.AndroidAssetDict
    public String assetFileName() {
        return "cncity.txt";
    }

    public CnCityDict(Context context) {
        super(context);
    }

    public static CnCityDict getInstance(Context context) {
        if (context != null) {
            if (singleton == null) {
                synchronized (CnCityDict.class) {
                    if (singleton == null) {
                        singleton = new CnCityDict(context);
                    }
                }
            }
            return singleton;
        }
        throw new IllegalArgumentException("context == null");
    }
}
