package d.e.b.g;

import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.os.Build;
import android.provider.MediaStore;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.serializer.SimplePropertyPreFilter;
import com.duoduo.data.model.Video;
import com.duoduo.data.model.r;
import com.duoduo.dj.App;
import com.duoduo.util.f0;
import com.duoduo.util.g;
import com.duoduo.util.i;
import com.duoduo.util.k0;
import com.duoduo.util.o;
import com.duoduo.util.p;
import com.duoduo.util.t;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* compiled from: ScanMgr.java */
/* loaded from: classes.dex */
public class n {

    /* renamed from: h  reason: collision with root package name */
    private static final String f8019h = "ScanMgr";

    /* renamed from: i  reason: collision with root package name */
    private static n f8020i = null;

    /* renamed from: j  reason: collision with root package name */
    private static final String f8021j = "Last_Scan_Json_Str";

    /* renamed from: k  reason: collision with root package name */
    private static final String f8022k = "Error_Scan_Json_Str";
    private static final String l = "DEL_ID_SET";
    private static final String m = "APP_DATA";

    /* renamed from: a  reason: collision with root package name */
    private boolean f8023a = false;

    /* renamed from: b  reason: collision with root package name */
    private List<r> f8024b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private List<r> f8025c = null;

    /* renamed from: d  reason: collision with root package name */
    private List<Video> f8026d = null;

    /* renamed from: e  reason: collision with root package name */
    public int f8027e = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f8028f = 0;

    /* renamed from: g  reason: collision with root package name */
    private HashSet<Integer> f8029g = new HashSet<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ScanMgr.java */
    /* loaded from: classes.dex */
    public class a extends TypeReference<HashSet<String>> {
        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ScanMgr.java */
    /* loaded from: classes.dex */
    public class b extends TypeReference<List<Video>> {
        b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ScanMgr.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8032a = new int[d.values().length];

        static {
            try {
                f8032a[d.DJDD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8032a[d.Kuwo.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8032a[d.Kugou.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8032a[d.QQMusic.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8032a[d.TTPod.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8032a[d.BaiduMusic.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8032a[d.NeteaseMusic.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ScanMgr.java */
    /* loaded from: classes.dex */
    public enum d {
        DJDD,
        Kugou,
        Kuwo,
        QQMusic,
        TTPod,
        BaiduMusic,
        NeteaseMusic
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ScanMgr.java */
    /* loaded from: classes.dex */
    public class e {

        /* renamed from: a  reason: collision with root package name */
        public String f8034a;

        /* renamed from: b  reason: collision with root package name */
        public String f8035b;

        public e(String str, String str2) {
            this.f8034a = str;
            this.f8035b = str2;
        }
    }

    private n() {
        i();
    }

    public static n h() {
        if (f8020i == null) {
            f8020i = new n();
        }
        return f8020i;
    }

    private void i() {
        String[] split;
        String f2 = com.duoduo.util.r0.b.c().f(m, l);
        if (!k0.e(f2)) {
            for (String str : f2.split("\t")) {
                if (!k0.e(str)) {
                    this.f8029g.add(Integer.valueOf(Integer.parseInt(str)));
                }
            }
        }
    }

    private void j() {
        StringBuilder sb = new StringBuilder();
        Iterator<Integer> it = this.f8029g.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append("\t");
        }
        com.duoduo.util.r0.b.c().a(m, t.T_YEAR, 64, l, sb.toString());
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [android.app.Application, com.duoduo.dj.App] */
    private List<r> k() {
        int i2;
        if (q.k().f8059c != null && q.k().f8059c.u != 0) {
            i2 = q.k().f8059c.u;
        } else if (q.k().f8059c == null || !q.k().f8059c.h()) {
            i2 = f.b().a("UserUpload", "MaxFileSize", 150);
        } else {
            i2 = f.b().a("UserUpload", "AuMaxFileSize", 200);
        }
        ArrayList arrayList = new ArrayList();
        Cursor query = App.d().getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "title", "artist", "_data", "is_music", "duration"}, null, null, "title_key");
        if (query != null) {
            while (query.moveToNext()) {
                try {
                    r rVar = new r();
                    String string = query.getString(query.getColumnIndexOrThrow("_data"));
                    rVar.f3687a = Math.abs(string.hashCode()) * (-1);
                    rVar.F = string;
                    rVar.f3689c = query.getString(query.getColumnIndexOrThrow("artist")).trim();
                    rVar.f3688b = query.getString(query.getColumnIndexOrThrow("title")).trim();
                    rVar.f3695i = query.getInt(query.getColumnIndexOrThrow("duration")) / 1000;
                    rVar.B = "本机乐库";
                    if (a(rVar, i2)) {
                        arrayList.add(rVar);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            query.close();
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [android.app.Application, com.duoduo.dj.App] */
    private List<Video> l() {
        int a2 = f.b().a("SVideo", "MaxFileSize", 20);
        ArrayList arrayList = new ArrayList();
        Cursor query = App.d().getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "title", "artist", "_data", "mime_type", "duration"}, null, null, "title");
        if (query != null) {
            while (query.moveToNext()) {
                try {
                    Video video = new Video();
                    String string = query.getString(query.getColumnIndexOrThrow("_data"));
                    video.f3577a = Math.abs(string.hashCode()) * (-1);
                    video.u = string;
                    video.f3578b = "";
                    video.f3582f = query.getInt(query.getColumnIndexOrThrow("duration")) / 1000;
                    video.f3583g = o.e(new File(string));
                    video.v = "LC";
                    if (a(video, a2)) {
                        video.r = d(string);
                        com.duoduo.util.v0.a.b(f8019h, video.u);
                        arrayList.add(video);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            query.close();
        }
        return arrayList;
    }

    public final boolean a(int i2) {
        for (int i3 = 0; i3 < this.f8024b.size(); i3++) {
            if (this.f8024b.get(i3).f3687a == i2) {
                this.f8024b.remove(i3);
            }
        }
        this.f8029g.add(Integer.valueOf(i2));
        j();
        return true;
    }

    public final List<r> b() {
        return this.f8024b;
    }

    public final List<r> c() {
        return k();
    }

    public final List<r> d() {
        if (this.f8025c == null) {
            this.f8025c = k();
        }
        return this.f8025c;
    }

    public boolean e() {
        return this.f8023a;
    }

    public final boolean f() {
        if (this.f8023a) {
            return true;
        }
        this.f8023a = true;
        List<r> a2 = a(d.DJDD, "DJDD/Download");
        this.f8024b.addAll(a2);
        this.f8027e = a2.size();
        this.f8024b.addAll(a(d.Kugou, "kgmusic/download"));
        this.f8024b.addAll(a(d.QQMusic, "qqmusic/song"));
        this.f8024b.addAll(a(d.Kuwo, "KuwoMusic/music"));
        this.f8024b.addAll(a(d.TTPod, "ttpod/song"));
        this.f8024b.addAll(a(d.BaiduMusic, "Baidu_music/download"));
        this.f8024b.addAll(a(d.NeteaseMusic, "netease/cloudmusic/Music"));
        this.f8028f = this.f8024b.size() - this.f8027e;
        return false;
    }

    public void g() {
        if (this.f8026d == null) {
            this.f8026d = new ArrayList();
            HashSet<String> hashSet = (HashSet) JSON.parseObject(f0.a(f8021j, "[]"), new a(), new Feature[0]);
            List<Video> list = (List) JSON.parseObject(f0.a(f8021j, "[]"), new b(), new Feature[0]);
            HashMap<String, Video> hashMap = new HashMap<>();
            if (list != null) {
                for (Video video : list) {
                    if (!hashMap.containsKey(video.u)) {
                        hashMap.put(video.u, video);
                    }
                }
            }
            List<Video> a2 = a(hashMap, hashSet);
            List<Video> l2 = l();
            for (Video video2 : a2) {
                this.f8026d.add(video2);
            }
            for (Video video3 : l2) {
                this.f8026d.add(video3);
            }
            SimplePropertyPreFilter simplePropertyPreFilter = new SimplePropertyPreFilter(Video.class, new String[]{"Id", "FilePath", "Cover", "Duration", "Size"});
            f0.b(f8021j, JSON.toJSONString(this.f8026d, simplePropertyPreFilter, new SerializerFeature[0]));
            f0.b(f8022k, JSON.toJSONString(this.f8026d, simplePropertyPreFilter, new SerializerFeature[0]));
        }
        i.b.a.c.e().c(new d.e.b.f.r(this.f8026d));
    }

    private Bitmap b(String str) {
        if (Build.VERSION.SDK_INT >= 10) {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    try {
                        try {
                            mediaMetadataRetriever.setDataSource(str);
                            Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(0L);
                            try {
                                mediaMetadataRetriever.release();
                                return frameAtTime;
                            } catch (RuntimeException e2) {
                                e2.printStackTrace();
                                return frameAtTime;
                            }
                        } catch (RuntimeException e3) {
                            e3.printStackTrace();
                            mediaMetadataRetriever.release();
                        }
                    } catch (IllegalArgumentException e4) {
                        e4.printStackTrace();
                        mediaMetadataRetriever.release();
                    }
                } catch (RuntimeException e5) {
                    e5.printStackTrace();
                }
            } catch (Throwable th) {
                try {
                    mediaMetadataRetriever.release();
                } catch (RuntimeException e6) {
                    e6.printStackTrace();
                }
                throw th;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0048 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v3, types: [android.content.Context, com.duoduo.dj.App] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int c(java.lang.String r7) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            java.lang.String r1 = "ScanMgr"
            r2 = 0
            r4 = 10
            if (r0 <= r4) goto L_0x0043
            android.media.MediaMetadataRetriever r0 = new android.media.MediaMetadataRetriever     // Catch: Exception -> 0x002d
            r0.<init>()     // Catch: Exception -> 0x002d
            com.duoduo.dj.App r4 = com.duoduo.dj.App.d()     // Catch: Exception -> 0x002d
            java.io.File r5 = new java.io.File     // Catch: Exception -> 0x002d
            r5.<init>(r7)     // Catch: Exception -> 0x002d
            android.net.Uri r5 = android.net.Uri.fromFile(r5)     // Catch: Exception -> 0x002d
            r0.setDataSource(r4, r5)     // Catch: Exception -> 0x002d
            r4 = 9
            java.lang.String r4 = r0.extractMetadata(r4)     // Catch: Exception -> 0x002d
            long r4 = java.lang.Long.parseLong(r4)     // Catch: Exception -> 0x002d
            r0.release()     // Catch: Exception -> 0x002e
            goto L_0x0044
        L_0x002d:
            r4 = r2
        L_0x002e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r6 = "duration_Retriever_err: "
            r0.append(r6)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            com.duoduo.util.v0.a.b(r1, r0)
            goto L_0x0044
        L_0x0043:
            r4 = r2
        L_0x0044:
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x0070
            android.media.MediaPlayer r0 = new android.media.MediaPlayer     // Catch: Exception -> 0x005c
            r0.<init>()     // Catch: Exception -> 0x005c
            r0.setDataSource(r7)     // Catch: Exception -> 0x005c
            r0.prepare()     // Catch: Exception -> 0x005c
            int r2 = r0.getDuration()     // Catch: Exception -> 0x005c
            long r4 = (long) r2     // Catch: Exception -> 0x005c
            r0.release()     // Catch: Exception -> 0x005c
            goto L_0x0070
        L_0x005c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "duration_player_err: "
            r0.append(r2)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            com.duoduo.util.v0.a.b(r1, r7)
        L_0x0070:
            int r7 = (int) r4
            int r7 = r7 / 1000
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: d.e.b.g.n.c(java.lang.String):int");
    }

    private String d(String str) {
        Bitmap bitmap;
        String str2 = i.a(20) + str.hashCode() + ".jpg";
        File file = new File(str2);
        if (!file.exists()) {
            try {
                if (Build.VERSION.SDK_INT < 10) {
                    bitmap = ThumbnailUtils.createVideoThumbnail(str, 2);
                } else {
                    Bitmap b2 = b(str);
                    bitmap = b2 == null ? ThumbnailUtils.createVideoThumbnail(str, 2) : b2;
                }
                if (bitmap != null) {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 70, fileOutputStream);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                }
            } catch (FileNotFoundException e2) {
                e2.printStackTrace();
                return null;
            } catch (IOException e3) {
                e3.printStackTrace();
                return null;
            } catch (Exception e4) {
                e4.printStackTrace();
                return null;
            }
        }
        return str2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.app.Application, com.duoduo.dj.App] */
    public TreeSet<String> a() {
        TreeSet<String> treeSet = new TreeSet<>();
        Cursor query = App.d().getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, null, null, null, null);
        if (query != null) {
            while (query.moveToNext()) {
                String string = query.getString(query.getColumnIndexOrThrow("_data"));
                if (string != null && !this.f8029g.contains(Integer.valueOf(Math.abs(string.hashCode()) * (-1))) && !string.contains("DJDD/Download") && !string.contains("kgmusic/download") && !string.contains("qqmusic/song") && !string.contains("KuwoMusic/music") && !string.contains("ttpod/song") && !string.contains("Baidu_music/download") && !string.contains("netease/cloudmusic/Music")) {
                    int lastIndexOf = string.lastIndexOf(com.github.mjdev.libaums.e.e.separator);
                    int length = (i.a(0) + com.github.mjdev.libaums.e.e.separator).length();
                    if (length >= 0 && lastIndexOf < string.length() && length < lastIndexOf) {
                        treeSet.add(string.substring(length, lastIndexOf));
                    }
                }
            }
            query.close();
        }
        return treeSet;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [android.app.Application, com.duoduo.dj.App] */
    public List<r> a(String str) {
        String str2 = i.a(0) + com.github.mjdev.libaums.e.e.separator + str;
        ArrayList arrayList = new ArrayList();
        Cursor query = App.d().getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, null, null, null, "title_key");
        if (query != null) {
            while (query.moveToNext()) {
                String string = query.getString(query.getColumnIndexOrThrow("_data"));
                if (string.startsWith(str2)) {
                    String string2 = query.getString(query.getColumnIndexOrThrow("title"));
                    String string3 = query.getString(query.getColumnIndexOrThrow("artist"));
                    int i2 = query.getInt(query.getColumnIndexOrThrow("duration"));
                    long j2 = query.getLong(query.getColumnIndexOrThrow("_size"));
                    int abs = Math.abs(string.hashCode()) * (-1);
                    if (!this.f8029g.contains(Integer.valueOf(abs))) {
                        if (string2.startsWith(g.DOWNLOAD_FILE_SUFF)) {
                            int length = string2.length();
                            try {
                                if (string2.endsWith("]")) {
                                    length -= 4;
                                }
                                string2 = string2.substring(g.DOWNLOAD_FILE_SUFF.length(), length);
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                        if (string3 == null || "<unknown>".equalsIgnoreCase(string3)) {
                            string3 = "";
                        }
                        r rVar = new r();
                        rVar.f3687a = abs;
                        rVar.F = string;
                        rVar.f3696j = j2;
                        rVar.f3695i = i2 / 1000;
                        rVar.f3688b = string2;
                        rVar.f3689c = string3;
                        a(rVar, string);
                        arrayList.add(rVar);
                    }
                }
            }
            query.close();
        }
        return arrayList;
    }

    private static void a(r rVar, String str) {
        if (str.contains(com.duoduo.util.b.APP_NAME)) {
            rVar.f3691e = "本地扫描";
            rVar.B = "DJ多多";
        } else if (str.contains("kgmusic")) {
            rVar.B = "酷狗音乐";
        } else if (str.contains("qqmusic")) {
            int indexOf = rVar.f3688b.indexOf(91);
            if (indexOf != -1) {
                rVar.f3688b = rVar.f3688b.substring(0, indexOf);
            }
            rVar.B = "QQ音乐";
        } else if (str.contains("KuwoMusic")) {
            rVar.B = "酷我音乐";
        } else if (str.contains("ttpod")) {
            rVar.B = "天天动听";
        } else if (str.contains("Baidu_music")) {
            rVar.B = "百度音乐";
        } else if (str.contains("netease/cloudmusic")) {
            rVar.B = "网易云音乐";
        } else {
            rVar.B = "本地文件夹";
        }
    }

    private List<r> a(d dVar, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(i.a(0));
        sb.append(com.github.mjdev.libaums.e.e.separator);
        sb.append(str);
        String sb2 = sb.toString();
        com.duoduo.util.v0.a.a(f8019h, "扫描路径：" + sb2);
        ArrayList arrayList = new ArrayList();
        File[] a2 = p.a(sb2, new String[]{".dat", ".mp3", ".flac", ".m4a", ".aac", ".ape"});
        if (a2 == null) {
            return arrayList;
        }
        for (File file : a2) {
            r rVar = new r();
            String absolutePath = file.getAbsolutePath();
            rVar.f3687a = Math.abs(absolutePath.hashCode()) * (-1);
            String j2 = p.j(absolutePath);
            rVar.F = absolutePath;
            rVar.f3696j = o.e(file);
            a(dVar, j2, rVar);
            if (!this.f8029g.contains(Integer.valueOf(rVar.f3687a)) && rVar.f3696j > 102400) {
                arrayList.add(rVar);
            }
        }
        return arrayList;
    }

    private void a(d dVar, String str, r rVar) {
        if (str != null) {
            if (str.startsWith(g.DOWNLOAD_FILE_SUFF)) {
                int length = str.length();
                try {
                    if (str.endsWith("]")) {
                        length -= 4;
                    }
                    str = str.substring(g.DOWNLOAD_FILE_SUFF.length(), length);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            String[] split = str.split("-");
            if (split.length != 0) {
                if (split.length == 1) {
                    rVar.f3688b = str;
                    rVar.f3691e = "本地扫描";
                    rVar.B = "DJ多多";
                    return;
                }
                switch (c.f8032a[dVar.ordinal()]) {
                    case 1:
                        rVar.f3688b = str;
                        rVar.f3691e = "本地扫描";
                        rVar.B = "DJ多多";
                        return;
                    case 2:
                        rVar.f3689c = split[1].trim();
                        rVar.f3688b = split[0].trim();
                        rVar.B = "酷我音乐";
                        return;
                    case 3:
                        rVar.f3689c = split[0].trim();
                        rVar.f3688b = split[1].trim();
                        rVar.B = "酷狗音乐";
                        return;
                    case 4:
                        rVar.f3689c = split[0].trim();
                        String trim = split[1].trim();
                        int indexOf = trim.indexOf(91);
                        if (indexOf != -1) {
                            trim = trim.substring(0, indexOf);
                        }
                        rVar.f3688b = trim;
                        rVar.B = "QQ音乐";
                        return;
                    case 5:
                        rVar.f3689c = split[0].trim();
                        rVar.f3688b = split[1].trim();
                        rVar.B = "天天动听";
                        return;
                    case 6:
                        if (split.length >= 4) {
                            rVar.f3689c = split[0].trim();
                            rVar.f3688b = split[2].trim();
                        } else {
                            rVar.f3688b = str;
                        }
                        rVar.B = "百度音乐";
                        return;
                    case 7:
                        rVar.f3689c = split[0].trim();
                        rVar.f3688b = split[1].trim();
                        rVar.B = "网易云音乐";
                        return;
                    default:
                        return;
                }
            }
        }
    }

    private boolean a(r rVar, int i2) {
        return !rVar.f3688b.startsWith("+86") && !rVar.f3688b.startsWith(g.DOWNLOAD_FILE_SUFF) && !"Meizu  Recorder".equals(rVar.f3689c) && rVar.f3695i >= 1 && o.e(new File(rVar.F)) <= ((long) ((i2 * 1024) * 1024)) && o.e(new File(rVar.F)) / ((long) rVar.f3695i) >= 11264;
    }

    private List<Video> a(HashMap<String, Video> hashMap, HashSet<String> hashSet) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("FH:Hv+R7T26fusq+vFF/1QWbYy567gpFQXCPOhA7CAhXqwCZcs1gWmbyqUGpy44pNF/39DwjRJVCHmx\nsS0XyWh9kw==\n");
        arrayList.add("SS:Hv+R7T26fusq+vFF/1QWbVrviXNjKPTjMZBbpfdeWOwkLdDckBag8dIviZABxs8gikSHnCmw4nkp\nGDwN14euqA==\n");
        arrayList.add("SS:Hv+R7T26fusq+vFF/1QWbVrviXNjKPTjMZBbpfdeWOwkLdDckBag8dIviZABxs8g5qqFLZ+Gjdfo\nRp2V2jjTKw==\n");
        List<String> b2 = f.b().b("SVideo", "PathMap", arrayList);
        ArrayList<e> arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < b2.size(); i2++) {
            String str = b2.get(i2);
            arrayList2.add(new e(com.duoduo.util.s0.c.e(str.substring(3)), str.substring(0, 2)));
        }
        int a2 = f.b().a("SVideo", "MaxFileSize", 20);
        String a3 = i.a(0);
        ArrayList arrayList3 = new ArrayList();
        for (e eVar : arrayList2) {
            arrayList3.addAll(a(a3 + com.github.mjdev.libaums.e.e.separator + eVar.f8034a, eVar.f8035b, a2, hashMap, hashSet));
        }
        return arrayList3;
    }

    private List<Video> a(String str, String str2, int i2, HashMap<String, Video> hashMap, HashSet<String> hashSet) {
        com.duoduo.util.v0.a.b("VideoScan", str);
        ArrayList arrayList = new ArrayList();
        for (File file : p.a(str, (String[]) null, 2)) {
            String absolutePath = file.getAbsolutePath();
            com.duoduo.util.v0.a.b("VideoScan", "\t" + absolutePath);
            if (hashMap.containsKey(absolutePath)) {
                Video video = hashMap.get(absolutePath);
                video.v = str2;
                if (p.p(video.r)) {
                    a(arrayList, video);
                } else if (!hashSet.contains(absolutePath)) {
                    Video a2 = a(i2, file);
                    if (a2 != null) {
                        a(arrayList, a2);
                    } else {
                        hashSet.add(absolutePath);
                    }
                }
            } else if (!hashSet.contains(absolutePath)) {
                Video a3 = a(i2, file);
                if (a3 != null) {
                    a3.v = str2;
                    a(arrayList, a3);
                } else {
                    hashSet.add(absolutePath);
                }
            }
        }
        return arrayList;
    }

    private void a(List<Video> list, Video video) {
        list.add(video);
        ArrayList arrayList = new ArrayList();
        arrayList.add(video);
        i.b.a.c.e().c(new d.e.b.f.r(arrayList, 1));
    }

    private Video a(int i2, File file) {
        Video video = new Video();
        video.u = file.getAbsolutePath();
        String str = video.u;
        if (str != null && !str.endsWith("jpg")) {
            video.f3578b = "";
            video.f3583g = o.e(file);
            long j2 = video.f3583g;
            if (j2 <= i2 * 1024 * 1024 && j2 >= 524288) {
                video.f3582f = c(video.u);
                if (a(video, i2)) {
                    video.r = d(video.u);
                    if (!p.p(video.r)) {
                        return null;
                    }
                    return video;
                }
                com.duoduo.util.v0.a.b(f8019h, video.r);
            }
        }
        return null;
    }

    public r a(File file) {
        r rVar = new r();
        String absolutePath = file.getAbsolutePath();
        rVar.f3687a = Math.abs(absolutePath.hashCode()) * (-1);
        String j2 = p.j(absolutePath);
        rVar.F = absolutePath;
        rVar.f3696j = o.e(file);
        rVar.f3688b = j2;
        rVar.f3689c = "未知歌手";
        return rVar;
    }

    private boolean a(Video video, int i2) {
        int i3;
        if (video.f3583g < 102400 || video.f3578b.startsWith(g.DOWNLOAD_FILE_SUFF) || (i3 = video.f3582f) > 300 || i3 < 7) {
            return false;
        }
        long j2 = video.f3583g;
        if (j2 > i2 * 1024 * 1024) {
            return false;
        }
        return i3 <= 0 || j2 / ((long) i3) <= 524288;
    }
}
