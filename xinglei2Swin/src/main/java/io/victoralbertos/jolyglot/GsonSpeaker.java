package io.victoralbertos.jolyglot;

import com.google.gson.Gson;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public class GsonSpeaker implements JolyglotGenerics {
    private final Gson gson;

    public GsonSpeaker(Gson gson) {
        this.gson = gson;
    }

    public GsonSpeaker() {
        this.gson = new Gson();
    }

    public String toJson(Object obj) {
        return this.gson.toJson(obj);
    }

    public String toJson(Object obj, Type type) {
        return this.gson.toJson(obj, type);
    }

    public <T> T fromJson(String str, Class<T> cls) throws RuntimeException {
        return this.gson.fromJson(str, cls);
    }

    public <T> T fromJson(String str, Type type) throws RuntimeException {
        return this.gson.fromJson(str, type);
    }

    public <T> T fromJson(java.io.File r4, java.lang.Class<T> r5) throws java.lang.RuntimeException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = this;
        r0 = 0;
        r1 = new java.io.BufferedReader;	 Catch:{ IOException -> 0x0024 }
        r2 = new java.io.FileReader;	 Catch:{ IOException -> 0x0024 }
        r4 = r4.getAbsoluteFile();	 Catch:{ IOException -> 0x0024 }
        r2.<init>(r4);	 Catch:{ IOException -> 0x0024 }
        r1.<init>(r2);	 Catch:{ IOException -> 0x0024 }
        r4 = r3.gson;	 Catch:{ IOException -> 0x001f, all -> 0x001c }
        r4 = r4.fromJson(r1, r5);	 Catch:{ IOException -> 0x001f, all -> 0x001c }
        r1.close();	 Catch:{ IOException -> 0x001f, all -> 0x001c }
        r1.close();	 Catch:{ IOException -> 0x001b }
    L_0x001b:
        return r4;
    L_0x001c:
        r4 = move-exception;
        r0 = r1;
        goto L_0x002b;
    L_0x001f:
        r4 = move-exception;
        r0 = r1;
        goto L_0x0025;
    L_0x0022:
        r4 = move-exception;
        goto L_0x002b;
    L_0x0024:
        r4 = move-exception;
    L_0x0025:
        r5 = new java.lang.RuntimeException;	 Catch:{ all -> 0x0022 }
        r5.<init>(r4);	 Catch:{ all -> 0x0022 }
        throw r5;	 Catch:{ all -> 0x0022 }
    L_0x002b:
        if (r0 == 0) goto L_0x0030;
    L_0x002d:
        r0.close();	 Catch:{ IOException -> 0x0030 }
    L_0x0030:
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.victoralbertos.jolyglot.GsonSpeaker.fromJson(java.io.File, java.lang.Class):T");
    }

    public <T> T fromJson(java.io.File r4, java.lang.reflect.Type r5) throws java.lang.RuntimeException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = this;
        r0 = 0;
        r1 = new java.io.BufferedReader;	 Catch:{ IOException -> 0x0024 }
        r2 = new java.io.FileReader;	 Catch:{ IOException -> 0x0024 }
        r4 = r4.getAbsoluteFile();	 Catch:{ IOException -> 0x0024 }
        r2.<init>(r4);	 Catch:{ IOException -> 0x0024 }
        r1.<init>(r2);	 Catch:{ IOException -> 0x0024 }
        r4 = r3.gson;	 Catch:{ IOException -> 0x001f, all -> 0x001c }
        r4 = r4.fromJson(r1, r5);	 Catch:{ IOException -> 0x001f, all -> 0x001c }
        r1.close();	 Catch:{ IOException -> 0x001f, all -> 0x001c }
        r1.close();	 Catch:{ IOException -> 0x001b }
    L_0x001b:
        return r4;
    L_0x001c:
        r4 = move-exception;
        r0 = r1;
        goto L_0x002b;
    L_0x001f:
        r4 = move-exception;
        r0 = r1;
        goto L_0x0025;
    L_0x0022:
        r4 = move-exception;
        goto L_0x002b;
    L_0x0024:
        r4 = move-exception;
    L_0x0025:
        r5 = new java.lang.RuntimeException;	 Catch:{ all -> 0x0022 }
        r5.<init>(r4);	 Catch:{ all -> 0x0022 }
        throw r5;	 Catch:{ all -> 0x0022 }
    L_0x002b:
        if (r0 == 0) goto L_0x0030;
    L_0x002d:
        r0.close();	 Catch:{ IOException -> 0x0030 }
    L_0x0030:
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.victoralbertos.jolyglot.GsonSpeaker.fromJson(java.io.File, java.lang.reflect.Type):T");
    }

    public GenericArrayType arrayOf(Type type) {
        return Types.arrayOf(type);
    }

    public ParameterizedType newParameterizedType(Type type, Type... typeArr) {
        return Types.newParameterizedType(type, typeArr);
    }
}
