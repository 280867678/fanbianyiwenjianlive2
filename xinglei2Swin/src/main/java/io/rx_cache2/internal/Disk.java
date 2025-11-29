package io.rx_cache2.internal;

import io.rx_cache2.internal.encrypt.FileEncryptor;
import io.victoralbertos.jolyglot.JolyglotGenerics;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

public final class Disk implements Persistence {
    private final File cacheDirectory;
    private final FileEncryptor fileEncryptor;
    private final JolyglotGenerics jolyglot;

    public <T> T retrieve(java.lang.String r1, java.lang.Class<T> r2, boolean r3, java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: io.rx_cache2.internal.Disk.retrieve(java.lang.String, java.lang.Class, boolean, java.lang.String):T
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
	at jadx.core.dex.nodes.MethodNode.initTryCatches(MethodNode.java:305)
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:105)
	... 5 more
*/
        /*
        r0 = this;
        r3 = r2.safetyKey(r3);
        r0 = new java.io.File;
        r1 = r2.cacheDirectory;
        r0.<init>(r1, r3);
        if (r5 == 0) goto L_0x0013;
        r3 = r2.fileEncryptor;
        r0 = r3.decrypt(r6, r0);
        r3 = r2.jolyglot;
        r3 = r3.fromJson(r0, r4);
        if (r5 == 0) goto L_0x001e;
        r0.delete();
        return r3;
        r3 = move-exception;
        if (r5 == 0) goto L_0x0025;
        r0.delete();
        throw r3;
        r3 = 0;
        if (r5 == 0) goto L_0x002d;
        r0.delete();
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.rx_cache2.internal.Disk.retrieve(java.lang.String, java.lang.Class, boolean, java.lang.String):T");
    }

    public <T> io.rx_cache2.internal.Record<T> retrieveRecord(java.lang.String r1, boolean r2, java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: io.rx_cache2.internal.Disk.retrieveRecord(java.lang.String, boolean, java.lang.String):io.rx_cache2.internal.Record<T>
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
	at jadx.core.dex.nodes.MethodNode.initTryCatches(MethodNode.java:305)
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:105)
	... 5 more
*/
        /*
        r0 = this;
        r0 = java.lang.Object.class;
        r1 = io.rx_cache2.internal.Record.class;
        r9 = r8.safetyKey(r9);
        r2 = new java.io.File;
        r3 = r8.cacheDirectory;
        r2.<init>(r3, r9);
        if (r10 == 0) goto L_0x0017;
        r9 = r8.fileEncryptor;
        r2 = r9.decrypt(r11, r2);
        r9 = r8.jolyglot;
        r11 = 1;
        r3 = new java.lang.reflect.Type[r11];
        r4 = 0;
        r3[r4] = r0;
        r9 = r9.newParameterizedType(r1, r3);
        r3 = r8.jolyglot;
        r9 = r3.fromJson(r2, r9);
        r9 = (io.rx_cache2.internal.Record) r9;
        r3 = r9.getDataClassName();
        if (r3 != 0) goto L_0x0033;
        r3 = r0;
        goto L_0x003b;
        r3 = r9.getDataClassName();
        r3 = java.lang.Class.forName(r3);
        r5 = r9.getDataCollectionClassName();
        if (r5 != 0) goto L_0x0042;
        goto L_0x004a;
        r0 = r9.getDataCollectionClassName();
        r0 = java.lang.Class.forName(r0);
        r5 = java.util.Collection.class;
        r5 = r5.isAssignableFrom(r0);
        r6 = r0.isArray();
        r7 = java.util.Map.class;
        r7 = r7.isAssignableFrom(r0);
        if (r5 == 0) goto L_0x007d;
        r9 = r8.jolyglot;
        r5 = new java.lang.reflect.Type[r11];
        r5[r4] = r3;
        r9 = r9.newParameterizedType(r0, r5);
        r0 = r8.jolyglot;
        r11 = new java.lang.reflect.Type[r11];
        r11[r4] = r9;
        r9 = r0.newParameterizedType(r1, r11);
        r11 = r8.jolyglot;
        r0 = r2.getAbsoluteFile();
        r9 = r11.fromJson(r0, r9);
        r9 = (io.rx_cache2.internal.Record) r9;
        goto L_0x00da;
        if (r6 == 0) goto L_0x0096;
        r9 = r8.jolyglot;
        r11 = new java.lang.reflect.Type[r11];
        r11[r4] = r0;
        r9 = r9.newParameterizedType(r1, r11);
        r11 = r8.jolyglot;
        r0 = r2.getAbsoluteFile();
        r9 = r11.fromJson(r0, r9);
        r9 = (io.rx_cache2.internal.Record) r9;
        goto L_0x00da;
        if (r7 == 0) goto L_0x00c4;
        r9 = r9.getDataKeyMapClassName();
        r9 = java.lang.Class.forName(r9);
        r5 = r8.jolyglot;
        r6 = 2;
        r6 = new java.lang.reflect.Type[r6];
        r6[r4] = r9;
        r6[r11] = r3;
        r9 = r5.newParameterizedType(r0, r6);
        r0 = r8.jolyglot;
        r11 = new java.lang.reflect.Type[r11];
        r11[r4] = r9;
        r9 = r0.newParameterizedType(r1, r11);
        r11 = r8.jolyglot;
        r0 = r2.getAbsoluteFile();
        r9 = r11.fromJson(r0, r9);
        r9 = (io.rx_cache2.internal.Record) r9;
        goto L_0x00da;
        r9 = r8.jolyglot;
        r11 = new java.lang.reflect.Type[r11];
        r11[r4] = r3;
        r9 = r9.newParameterizedType(r1, r11);
        r11 = r8.jolyglot;
        r0 = r2.getAbsoluteFile();
        r9 = r11.fromJson(r0, r9);
        r9 = (io.rx_cache2.internal.Record) r9;
        r0 = r2.length();
        r11 = (float) r0;
        r0 = 1149239296; // 0x44800000 float:1024.0 double:5.67799655E-315;
        r11 = r11 / r0;
        r11 = r11 / r0;
        r9.setSizeOnMb(r11);
        if (r10 == 0) goto L_0x00eb;
        r2.delete();
        return r9;
        r9 = move-exception;
        if (r10 == 0) goto L_0x00f2;
        r2.delete();
        throw r9;
        r9 = 0;
        if (r10 == 0) goto L_0x00fa;
        r2.delete();
        return r9;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.rx_cache2.internal.Disk.retrieveRecord(java.lang.String, boolean, java.lang.String):io.rx_cache2.internal.Record<T>");
    }

    @Inject
    public Disk(File file, FileEncryptor fileEncryptor, JolyglotGenerics jolyglotGenerics) {
        this.cacheDirectory = file;
        this.fileEncryptor = fileEncryptor;
        this.jolyglot = jolyglotGenerics;
    }

    public void saveRecord(String str, Record record, boolean z, String str2) {
        save(str, record, z, str2);
    }

    public List<String> allKeys() {
        List<String> arrayList = new ArrayList();
        File[] listFiles = this.cacheDirectory.listFiles();
        if (listFiles == null) {
            return arrayList;
        }
        for (File file : listFiles) {
            if (file.isFile()) {
                arrayList.add(file.getName());
            }
        }
        return arrayList;
    }

    public int storedMB() {
        File[] listFiles = this.cacheDirectory.listFiles();
        int i = 0;
        if (listFiles == null) {
            return 0;
        }
        long j = 0;
        while (i < listFiles.length) {
            j += listFiles[i].length();
            i++;
        }
        double d = (double) j;
        Double.isNaN(d);
        return (int) Math.ceil((d / 1024.0d) / 1024.0d);
    }

    public void save(String str, Object obj, boolean z, String str2) {
        str = safetyKey(str);
        if (obj instanceof Record) {
            obj = this.jolyglot.toJson(obj, this.jolyglot.newParameterizedType(obj.getClass(), Object.class));
        } else {
            obj = this.jolyglot.toJson(obj);
        }
        FileWriter fileWriter = null;
        try {
            FileWriter fileWriter2 = new FileWriter(new File(this.cacheDirectory, str), false);
            try {
                fileWriter2.write(obj);
                fileWriter2.flush();
                fileWriter2.close();
                if (z) {
                    this.fileEncryptor.encrypt(str2, new File(this.cacheDirectory, str));
                }
            } catch (Exception e) {
                str = e;
                fileWriter = fileWriter2;
                try {
                    throw new RuntimeException(str);
                } catch (Throwable th) {
                    str = th;
                    if (fileWriter != null) {
                        try {
                            fileWriter.flush();
                            fileWriter.close();
                        } catch (Object obj2) {
                            obj2.printStackTrace();
                        }
                    }
                    throw str;
                }
            } catch (Throwable th2) {
                str = th2;
                fileWriter = fileWriter2;
                if (fileWriter != null) {
                    fileWriter.flush();
                    fileWriter.close();
                }
                throw str;
            }
        } catch (Exception e2) {
            str = e2;
        }
    }

    public void evict(String str) {
        new File(this.cacheDirectory, safetyKey(str)).delete();
    }

    public void evictAll() {
        File[] listFiles = this.cacheDirectory.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                if (file != null) {
                    file.delete();
                }
            }
        }
    }

    public <C extends java.util.Collection<T>, T> C retrieveCollection(java.lang.String r4, java.lang.Class<C> r5, java.lang.Class<T> r6) {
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
        r4 = r3.safetyKey(r4);
        r0 = new java.io.File;	 Catch:{ Exception -> 0x0020 }
        r1 = r3.cacheDirectory;	 Catch:{ Exception -> 0x0020 }
        r0.<init>(r1, r4);	 Catch:{ Exception -> 0x0020 }
        r4 = r3.jolyglot;	 Catch:{ Exception -> 0x0020 }
        r1 = 1;	 Catch:{ Exception -> 0x0020 }
        r1 = new java.lang.reflect.Type[r1];	 Catch:{ Exception -> 0x0020 }
        r2 = 0;	 Catch:{ Exception -> 0x0020 }
        r1[r2] = r6;	 Catch:{ Exception -> 0x0020 }
        r4 = r4.newParameterizedType(r5, r1);	 Catch:{ Exception -> 0x0020 }
        r5 = r3.jolyglot;	 Catch:{ Exception -> 0x0020 }
        r4 = r5.fromJson(r0, r4);	 Catch:{ Exception -> 0x0020 }
        r4 = (java.util.Collection) r4;	 Catch:{ Exception -> 0x0020 }
        return r4;
    L_0x0020:
        r4 = 0;
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.rx_cache2.internal.Disk.retrieveCollection(java.lang.String, java.lang.Class, java.lang.Class):C");
    }

    public <M extends java.util.Map<K, V>, K, V> M retrieveMap(java.lang.String r4, java.lang.Class r5, java.lang.Class<K> r6, java.lang.Class<V> r7) {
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
        r4 = r3.safetyKey(r4);
        r0 = new java.io.File;	 Catch:{ Exception -> 0x0023 }
        r1 = r3.cacheDirectory;	 Catch:{ Exception -> 0x0023 }
        r0.<init>(r1, r4);	 Catch:{ Exception -> 0x0023 }
        r4 = r3.jolyglot;	 Catch:{ Exception -> 0x0023 }
        r1 = 2;	 Catch:{ Exception -> 0x0023 }
        r1 = new java.lang.reflect.Type[r1];	 Catch:{ Exception -> 0x0023 }
        r2 = 0;	 Catch:{ Exception -> 0x0023 }
        r1[r2] = r6;	 Catch:{ Exception -> 0x0023 }
        r6 = 1;	 Catch:{ Exception -> 0x0023 }
        r1[r6] = r7;	 Catch:{ Exception -> 0x0023 }
        r4 = r4.newParameterizedType(r5, r1);	 Catch:{ Exception -> 0x0023 }
        r5 = r3.jolyglot;	 Catch:{ Exception -> 0x0023 }
        r4 = r5.fromJson(r0, r4);	 Catch:{ Exception -> 0x0023 }
        r4 = (java.util.Map) r4;	 Catch:{ Exception -> 0x0023 }
        return r4;
    L_0x0023:
        r4 = 0;
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.rx_cache2.internal.Disk.retrieveMap(java.lang.String, java.lang.Class, java.lang.Class, java.lang.Class):M");
    }

    public <T> T[] retrieveArray(java.lang.String r3, java.lang.Class<T> r4) {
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
        r2 = this;
        r3 = r2.safetyKey(r3);
        r0 = new java.io.File;	 Catch:{ Exception -> 0x001d }
        r1 = r2.cacheDirectory;	 Catch:{ Exception -> 0x001d }
        r0.<init>(r1, r3);	 Catch:{ Exception -> 0x001d }
        r3 = 1;	 Catch:{ Exception -> 0x001d }
        r3 = java.lang.reflect.Array.newInstance(r4, r3);	 Catch:{ Exception -> 0x001d }
        r3 = r3.getClass();	 Catch:{ Exception -> 0x001d }
        r4 = r2.jolyglot;	 Catch:{ Exception -> 0x001d }
        r3 = r4.fromJson(r0, r3);	 Catch:{ Exception -> 0x001d }
        r3 = (java.lang.Object[]) r3;	 Catch:{ Exception -> 0x001d }
        return r3;
    L_0x001d:
        r3 = 0;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.rx_cache2.internal.Disk.retrieveArray(java.lang.String, java.lang.Class):T[]");
    }

    private String safetyKey(String str) {
        return str.replaceAll("/", "_");
    }
}
