package com.jess.arms.integration;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.util.ArrayList;
import java.util.List;

public final class ManifestParser {
    private static final String MODULE_VALUE = "ConfigModule";
    private final Context context;

    public ManifestParser(Context context) {
        this.context = context;
    }

    public List<ConfigModule> parse() {
        List<ConfigModule> arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfo = this.context.getPackageManager().getApplicationInfo(this.context.getPackageName(), 128);
            if (applicationInfo.metaData != null) {
                for (String str : applicationInfo.metaData.keySet()) {
                    if (MODULE_VALUE.equals(applicationInfo.metaData.get(str))) {
                        arrayList.add(parseModule(str));
                    }
                }
            }
            return arrayList;
        } catch (Throwable e) {
            e.printStackTrace();
            throw new RuntimeException("Unable to find metadata to parse ConfigModule", e);
        }
    }

    private static ConfigModule parseModule(String str) {
        StringBuilder stringBuilder;
        String str2 = "Unable to instantiate ConfigModule implementation for ";
        try {
            str = Class.forName(str);
            try {
                str = str.newInstance();
                if (str instanceof ConfigModule) {
                    return (ConfigModule) str;
                }
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Expected instanceof ConfigModule, but found: ");
                stringBuilder2.append(str);
                throw new RuntimeException(stringBuilder2.toString());
            } catch (Throwable e) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(str);
                throw new RuntimeException(stringBuilder.toString(), e);
            } catch (Throwable e2) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(str);
                throw new RuntimeException(stringBuilder.toString(), e2);
            }
        } catch (Throwable e3) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Unable to find ConfigModule implementation for ");
            stringBuilder3.append(str);
            throw new IllegalArgumentException(stringBuilder3.toString(), e3);
        }
    }
}
