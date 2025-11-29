package com.tencent.liteav.txcvodplayer.p385a;

import android.net.Uri;
import android.util.Log;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.tencent.ijk.media.player.IjkMediaMeta;
import java.io.File;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

/* renamed from: com.tencent.liteav.txcvodplayer.a.b */
/* loaded from: classes5.dex */
public class C12979b {

    /* renamed from: a */
    private static final String f45367a = "b";

    /* renamed from: b */
    private static C12979b f45368b = new C12979b();

    /* renamed from: c */
    private ArrayList<C12980a> f45369c;

    /* renamed from: d */
    private HashSet<C12980a> f45370d;

    /* renamed from: e */
    private String f45371e;

    /* renamed from: f */
    private int f45372f;

    /* renamed from: g */
    private String f45373g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.liteav.txcvodplayer.a.b$a */
    /* loaded from: classes5.dex */
    public static class C12980a implements Serializable {
        String fileType;
        String path;
        Long time;
        String url;

        C12980a() {
        }

        /* renamed from: a */
        public String m27656a() {
            return this.url;
        }

        /* renamed from: a */
        public void m27654a(String str) {
            this.url = str;
        }

        /* renamed from: b */
        public String m27653b() {
            return this.path;
        }

        /* renamed from: b */
        public void m27652b(String str) {
            this.path = str;
        }

        /* renamed from: c */
        public Long m27651c() {
            return this.time;
        }

        /* renamed from: a */
        public void m27655a(Long l) {
            this.time = l;
        }

        /* renamed from: c */
        public void m27650c(String str) {
            this.fileType = str;
        }

        /* renamed from: d */
        public String m27649d() {
            String str;
            if (this.fileType == null && (str = this.path) != null) {
                if (str.endsWith("mp4")) {
                    return "mp4";
                }
                if (this.path.endsWith("m3u8.sqlite")) {
                    return IjkMediaMeta.IJKM_KEY_M3U8;
                }
            }
            return this.fileType;
        }
    }

    /* renamed from: a */
    public static C12979b m27673a() {
        return f45368b;
    }

    /* renamed from: a */
    public void m27671a(int i) {
        this.f45372f = i;
    }

    /* renamed from: a */
    public void m27668a(String str) {
        this.f45373g = str;
    }

    /* renamed from: b */
    public void m27663b(String str) {
        String str2;
        if (str.endsWith("/")) {
            str2 = str.concat("txvodcache");
        } else {
            str2 = str.concat("/txvodcache");
        }
        String str3 = this.f45371e;
        if (str3 == null || !str3.equals(str2)) {
            this.f45371e = str2;
            String str4 = this.f45371e;
            if (str4 != null) {
                new File(str4).mkdirs();
                if (!m27665b()) {
                    m27660d();
                }
            }
        }
    }

    /* renamed from: c */
    public C12978a m27661c(String str) {
        String str2 = this.f45371e;
        if (!(str2 == null || str == null)) {
            File file = new File(str2);
            if (!file.mkdirs() && !file.isDirectory()) {
                return null;
            }
            Iterator<C12980a> it2 = this.f45369c.iterator();
            while (it2.hasNext()) {
                C12980a next = it2.next();
                if (next.url.equals(str)) {
                    m27669a(next);
                    this.f45370d.add(next);
                    return new C12978a(next.path, this.f45371e, next.fileType);
                }
            }
            Iterator<C12980a> it3 = this.f45369c.iterator();
            while (it3.hasNext() && this.f45369c.size() > this.f45372f) {
                C12980a next2 = it3.next();
                if (!this.f45370d.contains(next2)) {
                    m27664b(next2);
                    it3.remove();
                }
            }
            C12980a e = m27658e(str);
            if (e != null) {
                this.f45370d.add(e);
                return new C12978a(e.path, this.f45371e, e.fileType);
            }
        }
        return null;
    }

    /* renamed from: d */
    public boolean m27659d(String str) {
        Uri parse = Uri.parse(str);
        if (parse == null || parse.getPath() == null || parse.getScheme() == null || !parse.getScheme().startsWith("http")) {
            return false;
        }
        return parse.getPath().endsWith(".mp4") || parse.getPath().endsWith(IjkMediaMeta.IJKM_KEY_M3U8) || parse.getPath().endsWith(".MP4") || parse.getPath().endsWith("M3U8");
    }

    /* renamed from: b */
    boolean m27665b() {
        this.f45369c = new ArrayList<>();
        this.f45370d = new HashSet<>();
        try {
            for (Node firstChild = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new File(this.f45371e + "/tx_cache.xml")).getElementsByTagName("caches").item(0).getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
                C12980a aVar = new C12980a();
                for (Node firstChild2 = firstChild.getFirstChild(); firstChild2 != null; firstChild2 = firstChild2.getNextSibling()) {
                    if (firstChild2.getNodeName().equals("path")) {
                        aVar.m27652b(firstChild2.getFirstChild().getNodeValue());
                    } else if (firstChild2.getNodeName().equals(AopConstants.TIME_KEY)) {
                        aVar.m27655a(Long.valueOf(Long.parseLong(firstChild2.getFirstChild().getNodeValue())));
                    } else if (firstChild2.getNodeName().equals("url")) {
                        aVar.m27654a(firstChild2.getFirstChild().getNodeValue());
                    } else if (firstChild2.getNodeName().equals("fileType")) {
                        aVar.m27650c(firstChild2.getFirstChild().getNodeValue());
                    }
                }
                this.f45369c.add(aVar);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    /* renamed from: c */
    void m27662c() {
        try {
            Document newDocument = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
            Element createElement = newDocument.createElement("caches");
            newDocument.appendChild(createElement);
            Iterator<C12980a> it2 = this.f45369c.iterator();
            while (it2.hasNext()) {
                C12980a next = it2.next();
                Element createElement2 = newDocument.createElement("cache");
                createElement.appendChild(createElement2);
                Element createElement3 = newDocument.createElement("path");
                createElement3.appendChild(newDocument.createTextNode(next.m27653b()));
                createElement2.appendChild(createElement3);
                Element createElement4 = newDocument.createElement(AopConstants.TIME_KEY);
                createElement4.appendChild(newDocument.createTextNode(next.m27651c().toString()));
                createElement2.appendChild(createElement4);
                Element createElement5 = newDocument.createElement("url");
                createElement5.appendChild(newDocument.createTextNode(next.m27656a()));
                createElement2.appendChild(createElement5);
                Element createElement6 = newDocument.createElement("fileType");
                createElement6.appendChild(newDocument.createTextNode(next.m27649d()));
                createElement2.appendChild(createElement6);
            }
            Transformer newTransformer = TransformerFactory.newInstance().newTransformer();
            DOMSource dOMSource = new DOMSource(newDocument);
            StreamResult streamResult = new StreamResult();
            streamResult.setSystemId(new File(this.f45371e, "tx_cache.xml").getAbsolutePath());
            newTransformer.transform(dOMSource, streamResult);
            System.out.println("File saved!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    void m27669a(C12980a aVar) {
        aVar.time = Long.valueOf(System.currentTimeMillis());
        this.f45369c.remove(aVar);
        this.f45369c.add(aVar);
        m27662c();
    }

    /* renamed from: e */
    C12980a m27658e(String str) {
        C12980a aVar = new C12980a();
        aVar.url = str;
        aVar.time = Long.valueOf(System.currentTimeMillis());
        String f = m27657f(str);
        Uri parse = Uri.parse(str);
        if (parse.getPath().endsWith(".mp4") || parse.getPath().endsWith(".MP4")) {
            if (this.f45373g != null) {
                aVar.m27652b(f + "." + this.f45373g);
            } else {
                aVar.m27652b(f + ".mp4");
            }
            aVar.m27650c("mp4");
        } else if (!parse.getPath().endsWith(".m3u8") && !parse.getPath().endsWith(".M3U8")) {
            return null;
        } else {
            aVar.m27652b(f + ".m3u8.sqlite");
            aVar.m27650c(IjkMediaMeta.IJKM_KEY_M3U8);
        }
        this.f45369c.add(aVar);
        m27662c();
        return aVar;
    }

    /* renamed from: f */
    public static String m27657f(String str) {
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(digest.length * 2);
            for (byte b : digest) {
                int i = b & 255;
                if (i < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return null;
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    private void m27660d() {
        if (new File(this.f45371e).listFiles().length > 0) {
            String str = f45367a;
            Log.w(str, "!!!警告：TXVodPlayer缓存目录不为空 " + this.f45371e + "!!!");
        }
    }

    /* renamed from: a */
    private void m27667a(String str, String str2) {
        String str3 = this.f45371e + "/" + str;
        new File(str3).delete();
        if (str2.equals("mp4")) {
            new File(str3.concat(".info")).delete();
        }
        Log.w(f45367a, "delete " + str3);
    }

    /* renamed from: b */
    private void m27664b(C12980a aVar) {
        m27667a(aVar.m27653b(), aVar.m27649d());
    }

    /* renamed from: a */
    public void m27666a(String str, boolean z) {
        Iterator<C12980a> it2 = this.f45370d.iterator();
        while (it2.hasNext()) {
            C12980a next = it2.next();
            if (next.m27653b().equals(str)) {
                it2.remove();
                if (z) {
                    m27664b(next);
                    this.f45369c.remove(next);
                    m27662c();
                }
            }
        }
    }
}
