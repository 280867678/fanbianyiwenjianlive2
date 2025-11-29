package com.kwai.sodler.lib.c;

import java.util.HashMap;
import java.util.List;

/* loaded from: classes6.dex */
public final class b implements Comparable<b> {

    /* renamed from: a  reason: collision with root package name */
    public String f3978a;

    /* renamed from: b  reason: collision with root package name */
    public String f3979b;
    public String c;
    public long d;
    public boolean e;
    public String f;
    public boolean g = false;
    public boolean h = true;
    public HashMap<String, String> i = new HashMap<>(10);
    public List<String> j;
    public List<String> k;
    public ClassLoader l;

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(b bVar) {
        return -this.f3979b.compareTo(bVar.f3979b);
    }

    public final String toString() {
        return "RemotePluginInfo{pluginId='" + this.f3978a + "', version='" + this.f3979b + "', downloadUrl='" + this.c + "', fileSize=" + this.d + ", enable=" + this.e + ", md5sum='" + this.f + "', onlyWifiDownload=" + this.g + ", onlyWifiRetryDownload=" + this.h + ", soMd5s=" + this.i + ", hostPackages=" + this.j + ", hostInterfaces=" + this.k + '}';
    }
}
