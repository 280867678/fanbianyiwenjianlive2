package tencent.p050au;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.umeng.analytics.pro.UContent;
import java.io.File;
import java.util.ArrayList;
import tencent.p486os.C4211b;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;
import tencent.p768y0.Fragment;

/* renamed from: tencent.au.c */
/* loaded from: classes.dex */
public final class EasyImage {

    /* renamed from: a */
    public MediaFile f5661a;

    /* renamed from: b */
    public final String f5662b;

    /* renamed from: c */
    public final AbstractC0976d f5663c;

    /* compiled from: EasyImage.kt */
    /* renamed from: tencent.au.c$a */
    /* loaded from: classes.dex */
    public static final class C0972a {

        /* renamed from: a */
        public final Fragment f5664a;

        /* renamed from: b */
        public final Activity f5665b;

        /* renamed from: c */
        public final android.app.Fragment f5666c;

        public C0972a(Fragment mVar, Activity activity, android.app.Fragment fragment, int i) {
            mVar = (i & 1) != 0 ? null : mVar;
            activity = (i & 2) != 0 ? null : activity;
            fragment = (i & 4) != 0 ? null : fragment;
            this.f5664a = mVar;
            this.f5665b = activity;
            this.f5666c = fragment;
        }
    }

    /* compiled from: EasyImage.kt */
    /* renamed from: tencent.au.c$b */
    /* loaded from: classes.dex */
    public static final class C0973b {

        /* renamed from: f */
        public static final C0974a f5667f = new C0974a(null);

        /* renamed from: a */
        public String f5668a = "";

        /* renamed from: b */
        public String f5669b;

        /* renamed from: c */
        public ChooserType f5670c;

        /* renamed from: d */
        public AbstractC0976d f5671d;

        /* renamed from: e */
        public final Context f5672e;

        /* compiled from: EasyImage.kt */
        /* renamed from: tencent.au.c$b$a */
        /* loaded from: classes.dex */
        public static final class C0974a {
            public C0974a(DefaultConstructorMarker fVar) {
            }
        }

        public C0973b(Context context) {
            C5964j.m2153e(context, UContent.f3484Q);
            this.f5672e = context;
            String str = "EasyImage";
            try {
                str = context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
            } catch (Throwable th) {
                Log.e(str, "App name couldn't be found. Probably no label was specified in the AndroidManifest.xml. Using EasyImage as a folder name for files.");
                th.printStackTrace();
            }
            this.f5669b = str;
            this.f5670c = ChooserType.CAMERA_AND_DOCUMENTS;
            int i = AbstractC0976d.f5673a;
            this.f5671d = AbstractC0976d.C0977a.f5674b;
        }
    }

    /* compiled from: EasyImage.kt */
    /* renamed from: tencent.au.c$c */
    /* loaded from: classes.dex */
    public interface AbstractC0975c {
        /* renamed from: a */
        void mo9826a(Throwable th, MediaSource gVar);

        /* renamed from: b */
        void mo8280b(MediaFile[] fVarArr, MediaSource gVar);

        /* renamed from: c */
        void mo9825c(MediaSource gVar);
    }

    /* compiled from: EasyImage.kt */
    /* renamed from: tencent.au.c$d */
    /* loaded from: classes.dex */
    public interface AbstractC0976d {

        /* renamed from: a */
        public static final /* synthetic */ int f5673a = 0;

        /* compiled from: EasyImage.kt */
        /* renamed from: tencent.au.c$d$a */
        /* loaded from: classes.dex */
        public static final class C0977a implements AbstractC0976d {

            /* renamed from: b */
            public static final /* synthetic */ C0977a f5674b = new C0977a();

            @Override // tencent.p050au.EasyImage.AbstractC0976d
            /* renamed from: a */
            public Bundle mo9824a() {
                return new Bundle();
            }

            @Override // tencent.p050au.EasyImage.AbstractC0976d
            /* renamed from: b */
            public void mo9823b(Bundle bundle) {
            }
        }

        /* renamed from: a */
        Bundle mo9824a();

        /* renamed from: b */
        void mo9823b(Bundle bundle);
    }

    public EasyImage(Context context, String str, String str2, boolean z, ChooserType aVar, boolean z2, AbstractC0976d dVar, DefaultConstructorMarker fVar) {
        this.f5662b = str2;
        this.f5663c = dVar;
    }

    /* renamed from: a */
    public final void m9831a() {
        MediaFile fVar = this.f5661a;
        if (fVar != null) {
            StringBuilder T = outline.m3646T("Clearing reference to camera file of size: ");
            T.append(fVar.f5677b.length());
            Log.d("EasyImage", T.toString());
            this.f5661a = null;
            AbstractC0976d dVar = this.f5663c;
            Bundle bundle = new Bundle();
            bundle.putParcelable("last-camera-file-key", this.f5661a);
            dVar.mo9823b(bundle);
        }
    }

    /* renamed from: b */
    public final void m9830b(Intent intent, Activity activity, AbstractC0975c cVar) {
        MediaSource gVar = MediaSource.GALLERY;
        try {
            ClipData clipData = intent.getClipData();
            if (clipData != null) {
                Log.d("EasyImage", "Existing picture returned");
                ArrayList arrayList = new ArrayList();
                int itemCount = clipData.getItemCount();
                for (int i = 0; i < itemCount; i++) {
                    ClipData.Item itemAt = clipData.getItemAt(i);
                    C5964j.m2154d(itemAt, "clipData.getItemAt(i)");
                    Uri uri = itemAt.getUri();
                    Files eVar = Files.f5675a;
                    C5964j.m2154d(uri, "uri");
                    arrayList.add(new MediaFile(uri, eVar.m9822a(activity, uri)));
                }
                if (!arrayList.isEmpty()) {
                    Object[] array = arrayList.toArray(new MediaFile[0]);
                    if (array != null) {
                        cVar.mo8280b((MediaFile[]) array, gVar);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                } else {
                    C5964j.m2153e("No files were returned from gallery", "message");
                    cVar.mo9826a(new EasyImageException("No files were returned from gallery", null), gVar);
                }
                m9831a();
                return;
            }
            m9829c(intent, activity, cVar);
        } catch (Throwable th) {
            m9831a();
            th.printStackTrace();
            cVar.mo9826a(th, gVar);
        }
    }

    /* renamed from: c */
    public final void m9829c(Intent intent, Activity activity, AbstractC0975c cVar) {
        MediaSource gVar = MediaSource.DOCUMENTS;
        Log.d("EasyImage", "Existing picture returned from local storage");
        try {
            Uri data = intent.getData();
            C5964j.m2155c(data);
            C5964j.m2154d(data, "resultIntent.data!!");
            cVar.mo8280b(new MediaFile[]{new MediaFile(data, Files.f5675a.m9822a(activity, data))}, gVar);
        } catch (Throwable th) {
            th.printStackTrace();
            cVar.mo9826a(th, gVar);
        }
        m9831a();
    }

    /* renamed from: d */
    public final void m9828d(Activity activity, AbstractC0975c cVar) {
        MediaSource gVar = MediaSource.CAMERA_IMAGE;
        Log.d("EasyImage", "Picture returned from camera");
        MediaFile fVar = this.f5661a;
        if (fVar != null) {
            try {
                String uri = fVar.f5676a.toString();
                C5964j.m2154d(uri, "cameraFile.uri.toString()");
                if (uri.length() == 0) {
                    Uri uri2 = fVar.f5676a;
                    C5964j.m2153e(activity, UContent.f3484Q);
                    C5964j.m2153e(uri2, "uri");
                    activity.revokeUriPermission(uri2, 3);
                }
                Object[] array = C4211b.m5264g(fVar).toArray(new MediaFile[0]);
                if (array != null) {
                    cVar.mo8280b((MediaFile[]) array, gVar);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            } catch (Throwable th) {
                th.printStackTrace();
                cVar.mo9826a(new EasyImageException("Unable to get the picture returned from camera.", th), gVar);
            }
        }
        m9831a();
    }

    /* renamed from: e */
    public final void m9827e() {
        File file;
        MediaFile fVar = this.f5661a;
        if (fVar != null && (file = fVar.f5677b) != null) {
            StringBuilder T = outline.m3646T("Removing camera file of size: ");
            T.append(file.length());
            Log.d("EasyImage", T.toString());
            file.delete();
            Log.d("EasyImage", "Clearing reference to camera file");
            this.f5661a = null;
            AbstractC0976d dVar = this.f5663c;
            Bundle bundle = new Bundle();
            bundle.putParcelable("last-camera-file-key", this.f5661a);
            dVar.mo9823b(bundle);
        }
    }
}
