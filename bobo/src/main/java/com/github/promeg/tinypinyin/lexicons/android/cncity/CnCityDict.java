package com.github.promeg.tinypinyin.lexicons.android.cncity;

import android.content.Context;
import com.github.promeg.tinypinyin.android.asset.lexicons.AndroidAssetDict;

public final class CnCityDict extends AndroidAssetDict {
    static volatile CnCityDict singleton;

    /* access modifiers changed from: protected */
    @Override // com.github.promeg.tinypinyin.android.asset.lexicons.AndroidAssetDict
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
