package com.slzhibo.library.utils.picker;

import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p001v4.app.FragmentActivity;
import android.support.p001v4.app.LoaderManager;
import android.support.p001v4.content.Loader;
import com.luck.picture.lib.model.LocalMediaLoader;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.HJProductContentEntity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import p067e.slzhibo.library.utils.picker.PBitmapUtils;

/* loaded from: classes2.dex */
public class MediaItemsDataSource implements LoaderManager.LoaderCallbacks<Cursor> {

    /* renamed from: a */
    public WeakReference<FragmentActivity> f9757a;

    /* renamed from: b */
    public LoaderManager f9758b;

    /* renamed from: c */
    public AbstractC3225e f9759c;

    /* renamed from: f */
    public ImageSet f9762f;

    /* renamed from: g */
    public Cursor f9763g;

    /* renamed from: h */
    public Thread f9764h;

    /* renamed from: j */
    public AbstractC3224d f9766j;

    /* renamed from: d */
    public int f9760d = 40;

    /* renamed from: e */
    public Set<MimeType> f9761e = MimeType.ofAll();

    /* renamed from: i */
    public Runnable f9765i = new RunnableC3221a();

    /* renamed from: com.slzhibo.library.utils.picker.MediaItemsDataSource$a */
    /* loaded from: classes2.dex */
    public class RunnableC3221a implements Runnable {
        public RunnableC3221a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentActivity fragmentActivity = (FragmentActivity) MediaItemsDataSource.this.f9757a.get();
            ArrayList arrayList = new ArrayList();
            ArrayList<HJProductContentEntity> arrayList2 = new ArrayList<>();
            if (!fragmentActivity.isDestroyed() && !MediaItemsDataSource.this.f9763g.isClosed() && MediaItemsDataSource.this.f9763g.moveToFirst()) {
                do {
                    HJProductContentEntity hJProductContentEntity = new HJProductContentEntity();
                    try {
                        hJProductContentEntity.cursor_id = MediaItemsDataSource.this.m13108b(MediaItemsDataSource.this.f9763g, "_id");
                        hJProductContentEntity.mimeType = MediaItemsDataSource.this.m13105c(MediaItemsDataSource.this.f9763g, "mime_type");
                        hJProductContentEntity.displayName = MediaItemsDataSource.this.m13105c(MediaItemsDataSource.this.f9763g, "_display_name");
                        hJProductContentEntity.fileSize = MediaItemsDataSource.this.m13108b(MediaItemsDataSource.this.f9763g, "_size");
                        try {
                            hJProductContentEntity.path = MediaItemsDataSource.this.m13105c(MediaItemsDataSource.this.f9763g, "_data");
                        } catch (Exception unused) {
                        }
                        Uri uri = hJProductContentEntity.getUri();
                        if (uri != null) {
                            hJProductContentEntity.setUriPath(uri.toString());
                        }
                        if (hJProductContentEntity.path == null || hJProductContentEntity.path.length() == 0) {
                            hJProductContentEntity.path = uri.toString();
                        }
                        hJProductContentEntity.width = MediaItemsDataSource.this.m13120a(MediaItemsDataSource.this.f9763g, "width");
                        hJProductContentEntity.height = MediaItemsDataSource.this.m13120a(MediaItemsDataSource.this.f9763g, "height");
                        hJProductContentEntity.setVideo(MimeType.isVideo(hJProductContentEntity.mimeType));
                        hJProductContentEntity.time = MediaItemsDataSource.this.m13108b(MediaItemsDataSource.this.f9763g, "date_modified");
                        String str = hJProductContentEntity.path;
                        if (!(str == null || str.length() == 0)) {
                            if (hJProductContentEntity.isVideo()) {
                                MediaItemsDataSource mediaItemsDataSource = MediaItemsDataSource.this;
                                hJProductContentEntity.duration = mediaItemsDataSource.m13108b(mediaItemsDataSource.f9763g, LocalMediaLoader.DURATION);
                                if (MediaItemsDataSource.this.f9762f.isAllMedia()) {
                                    arrayList2.add(hJProductContentEntity);
                                }
                            } else if ((hJProductContentEntity.width == 0 || hJProductContentEntity.height == 0) && !hJProductContentEntity.isUriPath()) {
                                int[] a = PBitmapUtils.m1193a(hJProductContentEntity.path);
                                hJProductContentEntity.width = a[0];
                                hJProductContentEntity.height = a[1];
                            }
                            arrayList.add(hJProductContentEntity);
                            if (MediaItemsDataSource.this.f9766j != null && arrayList.size() == MediaItemsDataSource.this.f9760d) {
                                MediaItemsDataSource.this.m13118a(fragmentActivity, arrayList);
                            }
                        }
                    } catch (Exception unused2) {
                    }
                    if (fragmentActivity.isDestroyed() || MediaItemsDataSource.this.f9763g.isClosed()) {
                        break;
                    }
                } while (MediaItemsDataSource.this.f9763g.moveToNext());
            }
            ImageSet imageSet = null;
            if (arrayList2.size() > 0) {
                imageSet = new ImageSet();
                imageSet.f9756id = "-2";
                imageSet.coverPath = arrayList2.get(0).path;
                imageSet.cover = arrayList2.get(0);
                imageSet.count = arrayList2.size();
                imageSet.imageItems = arrayList2;
                imageSet.name = fragmentActivity.getString(R$string.fq_hj_str_folder_item_video);
            }
            MediaItemsDataSource.this.m13117a(fragmentActivity, arrayList, imageSet);
        }
    }

    /* renamed from: com.slzhibo.library.utils.picker.MediaItemsDataSource$b */
    /* loaded from: classes2.dex */
    public class RunnableC3222b implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ FragmentActivity f9768b;

        /* renamed from: c */
        public final /* synthetic */ ArrayList f9769c;

        public RunnableC3222b(FragmentActivity fragmentActivity, ArrayList arrayList) {
            this.f9768b = fragmentActivity;
            this.f9769c = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f9768b.isDestroyed()) {
                MediaItemsDataSource.this.f9766j.m13097a(this.f9769c);
                MediaItemsDataSource.this.f9766j = null;
            }
        }
    }

    /* renamed from: com.slzhibo.library.utils.picker.MediaItemsDataSource$c */
    /* loaded from: classes2.dex */
    public class RunnableC3223c implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ FragmentActivity f9771b;

        /* renamed from: c */
        public final /* synthetic */ ArrayList f9772c;

        /* renamed from: d */
        public final /* synthetic */ ImageSet f9773d;

        public RunnableC3223c(FragmentActivity fragmentActivity, ArrayList arrayList, ImageSet imageSet) {
            this.f9771b = fragmentActivity;
            this.f9772c = arrayList;
            this.f9773d = imageSet;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f9771b.isDestroyed()) {
                if (MediaItemsDataSource.this.f9759c != null) {
                    MediaItemsDataSource.this.f9759c.mo13096a(this.f9772c, this.f9773d);
                }
                if (MediaItemsDataSource.this.f9758b != null) {
                    MediaItemsDataSource.this.f9758b.destroyLoader(2);
                }
            }
        }
    }

    /* renamed from: com.slzhibo.library.utils.picker.MediaItemsDataSource$d */
    /* loaded from: classes2.dex */
    public interface AbstractC3224d {
        /* renamed from: a */
        void m13097a(ArrayList<HJProductContentEntity> arrayList);
    }

    /* renamed from: com.slzhibo.library.utils.picker.MediaItemsDataSource$e */
    /* loaded from: classes2.dex */
    public interface AbstractC3225e {
        /* renamed from: a */
        void mo13096a(ArrayList<HJProductContentEntity> arrayList, ImageSet imageSet);
    }

    public MediaItemsDataSource(FragmentActivity fragmentActivity, ImageSet imageSet) {
        this.f9762f = imageSet;
        this.f9757a = new WeakReference<>(fragmentActivity);
        this.f9758b = LoaderManager.getInstance(this.f9757a.get());
    }

    @Override // android.support.p001v4.app.LoaderManager.LoaderCallbacks
    @NonNull
    public Loader<Cursor> onCreateLoader(int i, Bundle bundle) {
        FragmentActivity fragmentActivity = this.f9757a.get();
        if (fragmentActivity == null) {
            return null;
        }
        return MediaItemsLoader.m13095a(fragmentActivity, this.f9762f, this.f9761e);
    }

    @Override // android.support.p001v4.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(@NonNull Loader<Cursor> loader) {
    }

    /* renamed from: d */
    public final int m13102d(Cursor cursor, String str) {
        try {
            return cursor.getColumnIndexOrThrow(str);
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: b */
    public final long m13108b(Cursor cursor, String str) {
        int d = m13102d(cursor, str);
        if (d != -1) {
            return cursor.getLong(d);
        }
        return 0L;
    }

    /* renamed from: c */
    public final String m13105c(Cursor cursor, String str) {
        int d = m13102d(cursor, str);
        return d != -1 ? cursor.getString(d) : "";
    }

    /* renamed from: a */
    public MediaItemsDataSource m13109a(Set<MimeType> set) {
        this.f9761e = set;
        return this;
    }

    /* renamed from: a */
    public void m13115a(AbstractC3225e eVar) {
        this.f9759c = eVar;
        this.f9758b.initLoader(2, null, this);
    }

    /* renamed from: a */
    public static MediaItemsDataSource m13119a(FragmentActivity fragmentActivity, ImageSet imageSet) {
        return new MediaItemsDataSource(fragmentActivity, imageSet);
    }

    /* renamed from: a */
    public void onLoadFinished(@NonNull Loader<Cursor> loader, Cursor cursor) {
        boolean z = true;
        boolean z2 = this.f9757a.get() == null;
        if (cursor != null) {
            z = false;
        }
        if ((!z2 && !z) && !cursor.isClosed()) {
            this.f9763g = cursor;
            Thread thread = this.f9764h;
            if (thread == null || !thread.isAlive()) {
                this.f9764h = new Thread(this.f9765i);
                this.f9764h.start();
            }
        }
    }

    /* renamed from: a */
    public final void m13118a(FragmentActivity fragmentActivity, ArrayList<HJProductContentEntity> arrayList) {
        fragmentActivity.runOnUiThread(new RunnableC3222b(fragmentActivity, arrayList));
    }

    /* renamed from: a */
    public final void m13117a(FragmentActivity fragmentActivity, ArrayList<HJProductContentEntity> arrayList, ImageSet imageSet) {
        fragmentActivity.runOnUiThread(new RunnableC3223c(fragmentActivity, arrayList, imageSet));
    }

    /* renamed from: a */
    public final int m13120a(Cursor cursor, String str) {
        int d = m13102d(cursor, str);
        if (d != -1) {
            return cursor.getInt(d);
        }
        return 0;
    }
}
