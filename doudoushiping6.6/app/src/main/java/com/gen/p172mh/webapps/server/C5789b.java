package com.gen.p172mh.webapps.server;

import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.gen.p172mh.webapps.pugins.C5768g;
import com.gen.p172mh.webapps.utils.ResourcesLoader;
import com.gen.p172mh.webapps.utils.Utils;
import com.github.p182a.p183a.C5839a;
import com.github.p182a.p183a.C5840b;
import com.xiaomi.mipush.sdk.C16737c;
import fi.iki.elonen.NanoHTTPD;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* renamed from: com.gen.mh.webapps.server.b */
/* loaded from: classes4.dex */
public class C5789b extends NanoHTTPD {

    /* renamed from: b */
    public static String f16832b = "/workhost";

    /* renamed from: a */
    IWebFragmentController f16833a;

    public C5789b(int i, IWebFragmentController iWebFragmentController) {
        super(i);
        this.f16833a = iWebFragmentController;
    }

    public C5789b(String str, int i, IWebFragmentController iWebFragmentController) {
        super(str, i);
        this.f16833a = iWebFragmentController;
    }

    @Override // fi.iki.elonen.NanoHTTPD
    /* renamed from: a */
    public NanoHTTPD.Response mo18205a(NanoHTTPD.AbstractC17475k kVar) {
        byte[] bArr;
        C5839a b = C5840b.m51427b().m51426b(Utils.getExtension(kVar.mo18118h()));
        String a = b == null ? "application/stream" : b.m51433a();
        kVar.mo18123c();
        C5768g serverPlugin = this.f16833a.getServerPlugin();
        StringBuilder sb = new StringBuilder();
        sb.append(m18179f() == null ? "127.0.0.1" : m18179f());
        sb.append(C16737c.f52579I);
        sb.append(m18186c());
        NanoHTTPD.Response a2 = serverPlugin.m51481a(sb.toString(), kVar, a);
        if (a2 != null) {
            return a2;
        }
        if (kVar.mo18118h().contains("/_res_")) {
            bArr = Utils.loadData((this.f16833a.getAppFilesDir() + kVar.mo18118h()).replace("/_res_", "").replace(this.f16833a.getWorkHost(), ""), Utils.ENCODE_TYPE.NORMAL, null);
        } else if (kVar.mo18118h().contains("/_tmp_")) {
            bArr = Utils.loadData((this.f16833a.getTempDir() + kVar.mo18118h()).replace("/_tmp_", "").replace(this.f16833a.getWorkHost(), ""), Utils.ENCODE_TYPE.NORMAL, null);
        } else {
            bArr = Utils.loadData((this.f16833a.getWorkPath() + kVar.mo18118h()).replace(this.f16833a.getWorkHost(), ""), Utils.ENCODE_TYPE.WORK, this.f16833a.getWACrypto());
        }
        if (bArr == null) {
            return m18210a(NanoHTTPD.Response.Status.OK, a, new ByteArrayInputStream(new byte[0]));
        }
        if (a.contains("text/html") && !this.f16833a.isOnline()) {
            bArr = m51473a(bArr);
        }
        return m18210a(NanoHTTPD.Response.Status.OK, a, new ByteArrayInputStream(bArr));
    }

    /* renamed from: a */
    public byte[] m51473a(byte[] bArr) {
        String defaultsPath = this.f16833a.getDefaultsPath();
        ResourcesLoader.ResourceType resourceType = this.f16833a.getResourceType();
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        final ArrayList arrayList = new ArrayList();
        ResourcesLoader.ListHandler listHandler = new ResourcesLoader.ListHandler() { // from class: com.gen.mh.webapps.server.b.1
            @Override // com.gen.p172mh.webapps.utils.ResourcesLoader.ListHandler
            public void onList(File file, boolean z) {
                if (z) {
                    arrayList.add(file);
                }
            }
        };
        ResourcesLoader.listAllFile(new File(defaultsPath + "/android"), listHandler);
        ResourcesLoader.listAllFile(new File(defaultsPath), listHandler);
        ResourcesLoader.listAllFile(new File(defaultsPath + "/api"), listHandler);
        int size = resourceType.getDirs().size();
        for (int i = 0; i < size; i++) {
            ResourcesLoader.listAllFile(new File(defaultsPath + "/" + resourceType.getDirs().get(i)), listHandler);
        }
        Collections.sort(arrayList, new Comparator<File>() { // from class: com.gen.mh.webapps.server.b.2
            /* renamed from: a */
            public int compare(File file, File file2) {
                return file.getName().compareTo(file2.getName());
            }
        });
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            File file = (File) it2.next();
            if (Utils.hasSuffix(file.getAbsolutePath(), ".pre.js")) {
                sb.append("<script type=\"application/javascript\" src=\"http://" + ResourcesLoader.DEFAULTS_HOST + file.getAbsolutePath().replace(defaultsPath, "") + "\"></script>\n");
            } else {
                sb2.append("<script type=\"application/javascript\" src=\"http://" + ResourcesLoader.DEFAULTS_HOST + file.getAbsolutePath().replace(defaultsPath, "") + "\"></script>\n");
            }
        }
        return Utils.inject(new String(bArr), sb.toString(), sb2.toString()).getBytes();
    }
}
