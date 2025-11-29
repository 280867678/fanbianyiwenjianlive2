package com.slzhibo.library.utils.tinypinyin;

import android.content.Context;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.utils.tinypinyin.pinyinhelper.PinyinMapDict;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public abstract class AndroidAssetDict extends PinyinMapDict {
    final Context mContext;
    final Map<String, String[]> mDict = new HashMap();

    protected abstract String assetFileName();

    public AndroidAssetDict(Context context) {
        this.mContext = context.getApplicationContext();
        init();
    }

    public Map<String, String[]> mapping() {
        return this.mDict;
    }

    private void init() {
        IOException e;
        Throwable th;
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(this.mContext.getAssets().open(assetFileName()), EncryptUtil.CHARSET));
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
                    e2 = e3;
                }
            }
        } catch (IOException e4) {
            IOException iOException = e4;
            bufferedReader = null;
            e2 = iOException;
            try {
                e2.printStackTrace();
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
            } catch (Throwable th2) {
                th = th2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e42) {
                        e42.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            Throwable th4 = th3;
            bufferedReader = null;
            th = th4;
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            throw th;
        }
    }
}
