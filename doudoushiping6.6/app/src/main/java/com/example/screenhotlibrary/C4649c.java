package com.example.screenhotlibrary;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.provider.MediaStore;
import android.support.p019v4.content.ContextCompat;

/* renamed from: com.example.screenhotlibrary.c */
/* loaded from: classes4.dex */
public class C4649c {

    /* renamed from: a */
    private static C4649c f13527a;

    /* renamed from: b */
    private static final String[] f13528b = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap"};

    /* renamed from: c */
    private static final String[] f13529c = {"_data", "datetaken"};

    /* renamed from: d */
    private Context f13530d;

    /* renamed from: e */
    private C4650a f13531e;

    /* renamed from: f */
    private C4650a f13532f;

    /* renamed from: g */
    private Handler f13533g;

    /* renamed from: h */
    private Handler f13534h;

    private C4649c() {
    }

    private C4649c(Context context) {
        this.f13530d = context;
        this.f13534h = new Handler();
    }

    /* renamed from: a */
    public static C4649c m55189a(Context context) {
        if (f13527a == null) {
            f13527a = new C4649c(context);
        }
        return f13527a;
    }

    /* renamed from: a */
    public void m55188a(AbstractC4648b bVar) {
        HandlerThread handlerThread = new HandlerThread("Screenshot_Observer");
        handlerThread.start();
        this.f13533g = new Handler(handlerThread.getLooper());
        this.f13531e = new C4650a(MediaStore.Images.Media.INTERNAL_CONTENT_URI, this.f13533g, bVar);
        this.f13532f = new C4650a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, this.f13533g, bVar);
        this.f13530d.getContentResolver().registerContentObserver(MediaStore.Images.Media.INTERNAL_CONTENT_URI, false, this.f13531e);
        this.f13530d.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, this.f13532f);
    }

    /* renamed from: a */
    public void m55190a() {
        if (this.f13531e != null && this.f13532f != null) {
            this.f13530d.getContentResolver().unregisterContentObserver(this.f13531e);
            this.f13530d.getContentResolver().unregisterContentObserver(this.f13532f);
        }
    }

    /* renamed from: com.example.screenhotlibrary.c$a */
    /* loaded from: classes4.dex */
    private class C4650a extends ContentObserver {

        /* renamed from: b */
        private Uri f13536b;

        /* renamed from: c */
        private AbstractC4648b f13537c;

        public C4650a(Uri uri, Handler handler, AbstractC4648b bVar) {
            super(handler);
            this.f13536b = uri;
            this.f13537c = bVar;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            m55183a(this.f13536b);
        }

        /* renamed from: a */
        private void m55183a(Uri uri) {
            Cursor query;
            if (ContextCompat.checkSelfPermission(C4649c.this.f13530d, "android.permission.READ_EXTERNAL_STORAGE") == 0 && (query = C4649c.this.f13530d.getContentResolver().query(uri, C4649c.f13529c, null, null, "date_added desc limit 1")) != null && query.moveToFirst()) {
                final String string = query.getString(query.getColumnIndex("_data"));
                final long j = query.getLong(query.getColumnIndex("datetaken"));
                if (m55181a(string)) {
                    C4649c.this.f13534h.post(new Runnable() { // from class: com.example.screenhotlibrary.c.a.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C4650a.this.f13537c.onScreenHotSuccess(string, j);
                        }
                    });
                }
            }
        }

        /* renamed from: a */
        private boolean m55181a(String str) {
            for (String str2 : C4649c.f13528b) {
                if (str.toLowerCase().contains(str2)) {
                    return true;
                }
            }
            return false;
        }
    }
}
