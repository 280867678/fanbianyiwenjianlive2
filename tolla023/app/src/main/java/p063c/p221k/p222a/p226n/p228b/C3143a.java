package p063c.p221k.p222a.p226n.p228b;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6827aq;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import p063c.p221k.p222a.C3136j;
import p063c.p221k.p222a.p226n.p228b.p229b.C3146a;
import p063c.p221k.p222a.p226n.p228b.p229b.C3147b;
import p063c.p221k.p222a.p226n.p228b.p229b.C3148c;
import p063c.p221k.p222a.p233o.C3155a;
import p063c.p221k.p222a.p234p.C3156a;
import p063c.p221k.p222a.p235q.p237b.C3158a;

/* renamed from: c.k.a.n.b.a */
/* loaded from: classes.dex */
public class C3143a {

    /* renamed from: a */
    public static C3143a f13108a;

    /* renamed from: c */
    public boolean f13110c = true;

    /* renamed from: b */
    public C3146a f13109b = new C3146a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.k.a.n.b.a$a */
    /* loaded from: classes.dex */
    public class RunnableC3144a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f13111a;

        /* renamed from: b */
        final /* synthetic */ AbstractC3145b f13112b;

        RunnableC3144a(Context context, AbstractC3145b abstractC3145b) {
            this.f13111a = context;
            this.f13112b = abstractC3145b;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3143a.this.f13109b.m16031c();
            C3143a.this.m16036f(this.f13111a);
            AbstractC3145b abstractC3145b = this.f13112b;
            if (abstractC3145b != null) {
                abstractC3145b.mo8958a();
            }
        }
    }

    /* renamed from: c.k.a.n.b.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC3145b {
        /* renamed from: a */
        void mo8958a();
    }

    private C3143a() {
    }

    /* renamed from: e */
    public static C3143a m16037e() {
        if (f13108a == null) {
            synchronized (C3143a.class) {
                if (f13108a == null) {
                    f13108a = new C3143a();
                }
            }
        }
        return f13108a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x015f, code lost:
        if (r7 >= p063c.p221k.p222a.p234p.C3156a.f13145b) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0234 A[ADDED_TO_REGION, EDGE_INSN: B:38:0x0234->B:35:0x0234 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01fd  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m16036f(Context context) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        File file;
        C3148c c3148c;
        File parentFile;
        if (C3156a.f13154k.size() > C3156a.f13147d) {
            throw new RuntimeException("AlbumBuilder: 默认勾选的图片张数不能大于设置的选择数！|默认勾选张数：" + C3156a.f13154k.size() + "|设置的选择数：" + C3156a.f13147d);
        }
        Uri contentUri = MediaStore.Files.getContentUri("external");
        String[] strArr = {String.valueOf(1), String.valueOf(3)};
        if (C3156a.m15997f()) {
            strArr = new String[]{String.valueOf(3)};
        }
        String[] strArr2 = strArr;
        ContentResolver contentResolver = context.getContentResolver();
        int i9 = Build.VERSION.SDK_INT;
        Cursor query = contentResolver.query(contentUri, i9 >= 16 ? new String[]{C6827aq.f27042d, "_data", "_display_name", "date_modified", "mime_type", "width", "height", "_size", "duration"} : new String[]{C6827aq.f27042d, "_data", "_display_name", "date_modified", "mime_type", "_size", "duration"}, "(media_type=? OR media_type=?) AND _size>0", strArr2, "date_modified DESC");
        if (query == null || !query.moveToFirst()) {
            return;
        }
        String m16039c = m16039c(context);
        String string = context.getString(C3136j.f13013l);
        int columnIndex = query.getColumnIndex(C6827aq.f27042d);
        int columnIndex2 = query.getColumnIndex("_data");
        int columnIndex3 = query.getColumnIndex("_display_name");
        int columnIndex4 = query.getColumnIndex("date_modified");
        int columnIndex5 = query.getColumnIndex("mime_type");
        int columnIndex6 = query.getColumnIndex("_size");
        int columnIndex7 = query.getColumnIndex("duration");
        if (i9 >= 16) {
            i = query.getColumnIndex("width");
            i2 = query.getColumnIndex("height");
        } else {
            i = 0;
            i2 = 0;
        }
        while (true) {
            String string2 = query.getString(columnIndex);
            String string3 = query.getString(columnIndex2);
            String string4 = query.getString(columnIndex3);
            long j = query.getLong(columnIndex4);
            String string5 = query.getString(columnIndex5);
            long j2 = query.getLong(columnIndex6);
            long j3 = query.getLong(columnIndex7);
            if (TextUtils.isEmpty(string3) || TextUtils.isEmpty(string5)) {
                i3 = i;
                i4 = columnIndex;
                i5 = columnIndex2;
            } else {
                i4 = columnIndex;
                boolean contains = string5.contains("video");
                i5 = columnIndex2;
                Uri withAppendedPath = Uri.withAppendedPath(contains ? MediaStore.Video.Media.EXTERNAL_CONTENT_URI : MediaStore.Images.Media.EXTERNAL_CONTENT_URI, string2);
                if ((!C3156a.m15997f() || contains) && ((C3156a.f13164u.isEmpty() || C3156a.m15998e(string5)) && ((C3156a.f13165v || (!string3.endsWith("gif") && !string5.endsWith("gif"))) && ((C3156a.f13166w || !contains) && j2 >= C3156a.f13146c && (!contains || (j3 > C3156a.f13168y && j3 < C3156a.f13169z)))))) {
                    if (!contains) {
                        i6 = columnIndex3;
                        if (Build.VERSION.SDK_INT >= 16) {
                            int i10 = query.getInt(i);
                            int i11 = query.getInt(i2);
                            if (i10 <= 0 || i11 <= 0) {
                                i3 = i;
                            } else {
                                i3 = i;
                                if (i10 >= C3156a.f13144a) {
                                }
                                if (!query.moveToNext() || !this.f13110c) {
                                    break;
                                }
                                columnIndex = i4;
                                columnIndex2 = i5;
                                columnIndex3 = i6;
                                i = i3;
                            }
                            i8 = i11;
                            i7 = i10;
                            file = new File(string3);
                            if (file.exists() && file.isFile()) {
                                c3148c = new C3148c(string4, withAppendedPath, string3, j, i7, i8, j2, j3, string5);
                                if (!C3156a.f13154k.isEmpty()) {
                                    Iterator<C3148c> it = C3156a.f13154k.iterator();
                                    while (it.hasNext()) {
                                        if (string3.equals(it.next().f13123c)) {
                                            c3148c.f13131k = C3156a.f13158o;
                                            C3155a.m16016a(c3148c);
                                        }
                                    }
                                }
                                if (this.f13109b.m16028f()) {
                                    this.f13109b.m16032b(m16039c, "", string3, withAppendedPath);
                                }
                                this.f13109b.m16029e(m16039c).m16026b(c3148c);
                                if (C3156a.f13166w && contains && !string.equals(m16039c)) {
                                    this.f13109b.m16032b(string, "", string3, withAppendedPath);
                                    this.f13109b.m16029e(string).m16026b(c3148c);
                                }
                                parentFile = new File(string3).getParentFile();
                                if (parentFile != null) {
                                    String absolutePath = parentFile.getAbsolutePath();
                                    String m15994a = C3158a.m15994a(absolutePath);
                                    this.f13109b.m16032b(m15994a, absolutePath, string3, withAppendedPath);
                                    this.f13109b.m16029e(m15994a).m16026b(c3148c);
                                }
                            }
                            if (!query.moveToNext()) {
                                break;
                            }
                            break;
                        }
                        i3 = i;
                    } else {
                        i3 = i;
                        i6 = columnIndex3;
                    }
                    i7 = 0;
                    i8 = 0;
                    file = new File(string3);
                    if (file.exists()) {
                        c3148c = new C3148c(string4, withAppendedPath, string3, j, i7, i8, j2, j3, string5);
                        if (!C3156a.f13154k.isEmpty()) {
                        }
                        if (this.f13109b.m16028f()) {
                        }
                        this.f13109b.m16029e(m16039c).m16026b(c3148c);
                        if (C3156a.f13166w) {
                            this.f13109b.m16032b(string, "", string3, withAppendedPath);
                            this.f13109b.m16029e(string).m16026b(c3148c);
                        }
                        parentFile = new File(string3).getParentFile();
                        if (parentFile != null) {
                        }
                    }
                    if (!query.moveToNext()) {
                    }
                } else {
                    i3 = i;
                }
            }
            i6 = columnIndex3;
            if (!query.moveToNext()) {
            }
        }
        query.close();
    }

    /* renamed from: b */
    public ArrayList<C3147b> m16040b() {
        return this.f13109b.f13114a;
    }

    /* renamed from: c */
    public String m16039c(Context context) {
        int i;
        String string = context.getString(C3136j.f13012k);
        if (C3156a.m15997f()) {
            i = C3136j.f13013l;
        } else if (C3156a.f13166w) {
            return string;
        } else {
            i = C3136j.f13011j;
        }
        return context.getString(i);
    }

    /* renamed from: d */
    public ArrayList<C3148c> m16038d(int i) {
        return this.f13109b.m16030d(i).f13120e;
    }

    /* renamed from: g */
    public void m16035g(Context context, AbstractC3145b abstractC3145b) {
        this.f13110c = true;
        new Thread(new RunnableC3144a(context, abstractC3145b)).start();
    }

    /* renamed from: h */
    public void m16034h() {
        this.f13110c = false;
    }
}
