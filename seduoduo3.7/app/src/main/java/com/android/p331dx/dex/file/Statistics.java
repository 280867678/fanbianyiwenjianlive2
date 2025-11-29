package com.android.p331dx.dex.file;

import com.android.p331dx.util.AnnotatedOutput;
import java.util.HashMap;
import java.util.TreeMap;

/* renamed from: com.android.dx.dex.file.Statistics */
/* loaded from: classes.dex */
public final class Statistics {

    /* renamed from: a */
    public final HashMap<String, Data> f10143a = new HashMap<>(50);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.dx.dex.file.Statistics$Data */
    /* loaded from: classes.dex */
    public static class Data {

        /* renamed from: a */
        public final String f10144a;

        /* renamed from: b */
        public int f10145b = 1;

        /* renamed from: c */
        public int f10146c;

        /* renamed from: d */
        public int f10147d;

        /* renamed from: e */
        public int f10148e;

        public Data(Item item, String str) {
            int d = item.mo34124d();
            this.f10144a = str;
            this.f10146c = d;
            this.f10147d = d;
            this.f10148e = d;
        }

        /* renamed from: a */
        public void m34135a(Item item) {
            int d = item.mo34124d();
            this.f10145b++;
            this.f10146c += d;
            if (d > this.f10147d) {
                this.f10147d = d;
            }
            if (d < this.f10148e) {
                this.f10148e = d;
            }
        }

        /* renamed from: a */
        public void m34133a(AnnotatedOutput annotatedOutput) {
            annotatedOutput.mo33339a(m34136a());
        }

        /* renamed from: a */
        public String m34136a() {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("  ");
            sb2.append(this.f10144a);
            sb2.append(": ");
            sb2.append(this.f10145b);
            sb2.append(" item");
            sb2.append(this.f10145b == 1 ? "" : "s");
            sb2.append("; ");
            sb2.append(this.f10146c);
            sb2.append(" bytes total\n");
            sb.append(sb2.toString());
            if (this.f10148e == this.f10147d) {
                sb.append("    " + this.f10148e + " bytes/item\n");
            } else {
                int i = this.f10146c / this.f10145b;
                sb.append("    " + this.f10148e + ".." + this.f10147d + " bytes/item; average " + i + "\n");
            }
            return sb.toString();
        }
    }

    /* renamed from: a */
    public void m34139a(Item item) {
        String c = item.m34196c();
        Data data = this.f10143a.get(c);
        if (data == null) {
            this.f10143a.put(c, new Data(item, c));
        } else {
            data.m34135a(item);
        }
    }

    /* renamed from: a */
    public void m34138a(Section section) {
        for (Item item : section.mo34118d()) {
            m34139a(item);
        }
    }

    /* renamed from: a */
    public final void m34137a(AnnotatedOutput annotatedOutput) {
        if (this.f10143a.size() != 0) {
            annotatedOutput.mo33342a(0, "\nstatistics:\n");
            TreeMap treeMap = new TreeMap();
            for (Data data : this.f10143a.values()) {
                treeMap.put(data.f10144a, data);
            }
            for (Data data2 : treeMap.values()) {
                data2.m34133a(annotatedOutput);
            }
        }
    }

    /* renamed from: a */
    public String m34140a() {
        StringBuilder sb = new StringBuilder();
        sb.append("Statistics:\n");
        TreeMap treeMap = new TreeMap();
        for (Data data : this.f10143a.values()) {
            treeMap.put(data.f10144a, data);
        }
        for (Data data2 : treeMap.values()) {
            sb.append(data2.m34136a());
        }
        return sb.toString();
    }
}
