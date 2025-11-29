package com.github.promeg.tinypinyin.android.asset.lexicons;

import android.content.Context;
import com.github.promeg.pinyinhelper.PinyinMapDict;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public abstract class AndroidAssetDict extends PinyinMapDict {
    final Context mContext;
    final Map<String, String[]> mDict = new HashMap();

    /* access modifiers changed from: protected */
    public abstract String assetFileName();

    public AndroidAssetDict(Context context) {
        this.mContext = context.getApplicationContext();
        init();
    }

    @Override // com.github.promeg.pinyinhelper.PinyinMapDict
    public Map<String, String[]> mapping() {
        return this.mDict;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x005d A[SYNTHETIC, Splitter:B:26:0x005d] */
    /* JADX WARNING: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    private void init() {
        BufferedReader bufferedReader;
        Throwable th;
        IOException e;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(this.mContext.getAssets().open(assetFileName())));
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        String[] split = readLine.split("\\s+");
                        if (split != null && split.length == 2) {
                            this.mDict.put(split[1], split[0].split("'"));
                        }
                    } else {
                        try {
                            bufferedReader.close();
                            return;
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            return;
                        }
                    }
                } catch (IOException e3) {
                    e = e3;
                    try {
                        e.printStackTrace();
                        if (bufferedReader == null) {
                            bufferedReader.close();
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
            }
        } catch (IOException e5) {
            bufferedReader = null;
            e = e5;
            e.printStackTrace();
            if (bufferedReader == null) {
            }
        } catch (Throwable th3) {
            bufferedReader = null;
            th = th3;
            if (bufferedReader != null) {
            }
            throw th;
        }
    }
}
