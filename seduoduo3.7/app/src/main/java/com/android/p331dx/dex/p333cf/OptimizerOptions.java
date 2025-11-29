package com.android.p331dx.dex.p333cf;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;

/* renamed from: com.android.dx.dex.cf.OptimizerOptions */
/* loaded from: classes.dex */
public class OptimizerOptions {

    /* renamed from: a */
    public HashSet<String> f9608a;

    /* renamed from: b */
    public HashSet<String> f9609b;

    /* renamed from: c */
    public boolean f9610c;

    /* renamed from: a */
    public void m34576a(String str, String str2) {
        if (!this.f9610c) {
            if (str == null || str2 == null) {
                if (str != null) {
                    this.f9608a = m34577a(str);
                }
                if (str2 != null) {
                    this.f9609b = m34577a(str2);
                }
                this.f9610c = true;
                return;
            }
            throw new RuntimeException("optimize and don't optimize lists  are mutually exclusive.");
        }
    }

    /* renamed from: b */
    public boolean m34575b(String str) {
        HashSet<String> hashSet = this.f9608a;
        if (hashSet != null) {
            return hashSet.contains(str);
        }
        HashSet<String> hashSet2 = this.f9609b;
        if (hashSet2 != null) {
            return !hashSet2.contains(str);
        }
        return true;
    }

    /* renamed from: a */
    public static HashSet<String> m34577a(String str) {
        HashSet<String> hashSet = new HashSet<>();
        try {
            FileReader fileReader = new FileReader(str);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    hashSet.add(readLine);
                } else {
                    fileReader.close();
                    return hashSet;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Error with optimize list: " + str, e);
        }
    }
}
