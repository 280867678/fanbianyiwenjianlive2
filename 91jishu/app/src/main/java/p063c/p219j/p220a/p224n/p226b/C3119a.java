package p063c.p219j.p220a.p224n.p226b;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6485aq;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import p063c.p219j.p220a.C3112j;
import p063c.p219j.p220a.p224n.p226b.p227b.C3122a;
import p063c.p219j.p220a.p224n.p226b.p227b.C3123b;
import p063c.p219j.p220a.p224n.p226b.p227b.C3124c;
import p063c.p219j.p220a.p231o.C3131a;
import p063c.p219j.p220a.p232p.C3132a;
import p063c.p219j.p220a.p233q.p235b.C3134a;

/* renamed from: c.j.a.n.b.a */
/* loaded from: classes.dex */
public class C3119a {

    /* renamed from: a */
    public static C3119a f13080a;

    /* renamed from: c */
    public boolean f13082c = true;

    /* renamed from: b */
    public C3122a f13081b = new C3122a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.n.b.a$a */
    /* loaded from: classes.dex */
    public class RunnableC3120a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f13083a;

        /* renamed from: b */
        final /* synthetic */ AbstractC3121b f13084b;

        RunnableC3120a(Context context, AbstractC3121b abstractC3121b) {
            this.f13083a = context;
            this.f13084b = abstractC3121b;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3119a.this.f13081b.m15030c();
            C3119a.this.m15035f(this.f13083a);
            AbstractC3121b abstractC3121b = this.f13084b;
            if (abstractC3121b != null) {
                abstractC3121b.mo8048a();
            }
        }
    }

    /* renamed from: c.j.a.n.b.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC3121b {
        /* renamed from: a */
        void mo8048a();
    }

    private C3119a() {
    }

    /* renamed from: e */
    public static C3119a m15036e() {
        if (f13080a == null) {
            synchronized (C3119a.class) {
                if (f13080a == null) {
                    f13080a = new C3119a();
                }
            }
        }
        return f13080a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x015f, code lost:
        if (r7 >= p063c.p219j.p220a.p232p.C3132a.f13117b) goto L69;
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
    public void m15035f(Context context) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        File file;
        C3124c c3124c;
        File parentFile;
        if (C3132a.f13126k.size() > C3132a.f13119d) {
            throw new RuntimeException("AlbumBuilder: 默认勾选的图片张数不能大于设置的选择数！|默认勾选张数：" + C3132a.f13126k.size() + "|设置的选择数：" + C3132a.f13119d);
        }
        Uri contentUri = MediaStore.Files.getContentUri("external");
        String[] strArr = {String.valueOf(1), String.valueOf(3)};
        if (C3132a.m14996f()) {
            strArr = new String[]{String.valueOf(3)};
        }
        String[] strArr2 = strArr;
        ContentResolver contentResolver = context.getContentResolver();
        int i9 = Build.VERSION.SDK_INT;
        Cursor query = contentResolver.query(contentUri, i9 >= 16 ? new String[]{C6485aq.f26284d, "_data", "_display_name", "date_modified", "mime_type", "width", "height", "_size", "duration"} : new String[]{C6485aq.f26284d, "_data", "_display_name", "date_modified", "mime_type", "_size", "duration"}, "(media_type=? OR media_type=?) AND _size>0", strArr2, "date_modified DESC");
        if (query == null || !query.moveToFirst()) {
            return;
        }
        String m15038c = m15038c(context);
        String string = context.getString(C3112j.f12985l);
        int columnIndex = query.getColumnIndex(C6485aq.f26284d);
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
                if ((!C3132a.m14996f() || contains) && ((C3132a.f13136u.isEmpty() || C3132a.m14997e(string5)) && ((C3132a.f13137v || (!string3.endsWith("gif") && !string5.endsWith("gif"))) && ((C3132a.f13138w || !contains) && j2 >= C3132a.f13118c && (!contains || (j3 > C3132a.f13140y && j3 < C3132a.f13141z)))))) {
                    if (!contains) {
                        i6 = columnIndex3;
                        if (Build.VERSION.SDK_INT >= 16) {
                            int i10 = query.getInt(i);
                            int i11 = query.getInt(i2);
                            if (i10 <= 0 || i11 <= 0) {
                                i3 = i;
                            } else {
                                i3 = i;
                                if (i10 >= C3132a.f13116a) {
                                }
                                if (!query.moveToNext() || !this.f13082c) {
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
                                c3124c = new C3124c(string4, withAppendedPath, string3, j, i7, i8, j2, j3, string5);
                                if (!C3132a.f13126k.isEmpty()) {
                                    Iterator<C3124c> it = C3132a.f13126k.iterator();
                                    while (it.hasNext()) {
                                        if (string3.equals(it.next().f13095c)) {
                                            c3124c.f13103k = C3132a.f13130o;
                                            C3131a.m15015a(c3124c);
                                        }
                                    }
                                }
                                if (this.f13081b.m15027f()) {
                                    this.f13081b.m15031b(m15038c, "", string3, withAppendedPath);
                                }
                                this.f13081b.m15028e(m15038c).m15025b(c3124c);
                                if (C3132a.f13138w && contains && !string.equals(m15038c)) {
                                    this.f13081b.m15031b(string, "", string3, withAppendedPath);
                                    this.f13081b.m15028e(string).m15025b(c3124c);
                                }
                                parentFile = new File(string3).getParentFile();
                                if (parentFile != null) {
                                    String absolutePath = parentFile.getAbsolutePath();
                                    String m14993a = C3134a.m14993a(absolutePath);
                                    this.f13081b.m15031b(m14993a, absolutePath, string3, withAppendedPath);
                                    this.f13081b.m15028e(m14993a).m15025b(c3124c);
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
                        c3124c = new C3124c(string4, withAppendedPath, string3, j, i7, i8, j2, j3, string5);
                        if (!C3132a.f13126k.isEmpty()) {
                        }
                        if (this.f13081b.m15027f()) {
                        }
                        this.f13081b.m15028e(m15038c).m15025b(c3124c);
                        if (C3132a.f13138w) {
                            this.f13081b.m15031b(string, "", string3, withAppendedPath);
                            this.f13081b.m15028e(string).m15025b(c3124c);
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
    public ArrayList<C3123b> m15039b() {
        return this.f13081b.f13086a;
    }

    /* renamed from: c */
    public String m15038c(Context context) {
        int i;
        String string = context.getString(C3112j.f12984k);
        if (C3132a.m14996f()) {
            i = C3112j.f12985l;
        } else if (C3132a.f13138w) {
            return string;
        } else {
            i = C3112j.f12983j;
        }
        return context.getString(i);
    }

    /* renamed from: d */
    public ArrayList<C3124c> m15037d(int i) {
        return this.f13081b.m15029d(i).f13092e;
    }

    /* renamed from: g */
    public void m15034g(Context context, AbstractC3121b abstractC3121b) {
        this.f13082c = true;
        new Thread(new RunnableC3120a(context, abstractC3121b)).start();
    }

    /* renamed from: h */
    public void m15033h() {
        this.f13082c = false;
    }
}
