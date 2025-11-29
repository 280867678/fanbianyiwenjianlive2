package com.slzhibo.library.utils.picker;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.loader.app.LoaderManager;
import androidx.loader.app.LoaderManager.LoaderCallbacks;
import androidx.loader.content.Loader;
import com.slzhibo.library.model.HJProductContentEntity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;

public class MediaItemsDataSource implements LoaderCallbacks<Cursor> {
    private static final int LOADER_ID = 2;
    private Cursor cursor;
    private WeakReference<FragmentActivity> mContext;
    private LoaderManager mLoaderManager;
    private MediaItemProvider mediaItemProvider;
    private Set<MimeType> mimeTypeSet = MimeType.ofAll();
    private MediaItemPreloadProvider preloadProvider;
    private int preloadSize = 40;
    private Runnable runnable = new Runnable() {
        public void run() {
            /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.slzhibo.library.utils.picker.MediaItemsDataSource.1.run():void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:256)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
            /*
            r0 = this;
            r0 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r0 = r0.mContext;
            r0 = r0.get();
            r0 = (androidx.fragment.app.FragmentActivity) r0;
            r1 = new java.util.ArrayList;
            r1.<init>();
            r2 = new java.util.ArrayList;
            r2.<init>();
            r3 = r0.isDestroyed();
            r4 = 0;
            if (r3 != 0) goto L_0x016a;
            r3 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r3 = r3.cursor;
            r3 = r3.isClosed();
            if (r3 != 0) goto L_0x016a;
            r3 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r3 = r3.cursor;
            r3 = r3.moveToFirst();
            if (r3 == 0) goto L_0x016a;
            r3 = new com.slzhibo.library.model.HJProductContentEntity;
            r3.<init>();
            r5 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r6 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r6 = r6.cursor;
            r7 = "_id";
            r5 = r5.getLong(r6, r7);
            r3.cursor_id = r5;
            r5 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r6 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r6 = r6.cursor;
            r7 = "mime_type";
            r5 = r5.getString(r6, r7);
            r3.mimeType = r5;
            r5 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r6 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r6 = r6.cursor;
            r7 = "_display_name";
            r5 = r5.getString(r6, r7);
            r3.displayName = r5;
            r5 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r6 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r6 = r6.cursor;
            r7 = "_size";
            r5 = r5.getLong(r6, r7);
            r3.fileSize = r5;
            r5 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r6 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r6 = r6.cursor;
            r7 = "_data";
            r5 = r5.getString(r6, r7);
            r3.path = r5;
            r5 = r3.getUri();
            if (r5 == 0) goto L_0x0097;
            r6 = r5.toString();
            r3.setUriPath(r6);
            r6 = r3.path;
            if (r6 == 0) goto L_0x00a3;
            r6 = r3.path;
            r6 = r6.length();
            if (r6 != 0) goto L_0x00a9;
            r5 = r5.toString();
            r3.path = r5;
            r5 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r6 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r6 = r6.cursor;
            r7 = "width";
            r5 = r5.getInt(r6, r7);
            r3.width = r5;
            r5 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r6 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r6 = r6.cursor;
            r7 = "height";
            r5 = r5.getInt(r6, r7);
            r3.height = r5;
            r5 = r3.mimeType;
            r5 = com.slzhibo.library.utils.picker.MimeType.isVideo(r5);
            r3.setVideo(r5);
            r5 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r6 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r6 = r6.cursor;
            r7 = "date_modified";
            r5 = r5.getLong(r6, r7);
            r3.time = r5;
            r5 = r3.path;
            if (r5 == 0) goto L_0x014c;
            r5 = r5.length();
            if (r5 != 0) goto L_0x00ed;
            goto L_0x014c;
            r5 = r3.isVideo();
            if (r5 == 0) goto L_0x0111;
            r5 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r6 = r5.cursor;
            r7 = "duration";
            r5 = r5.getLong(r6, r7);
            r3.duration = r5;
            r5 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r5 = r5.set;
            r5 = r5.isAllMedia();
            if (r5 == 0) goto L_0x012e;
            r2.add(r3);
            goto L_0x012e;
            r5 = r3.width;
            if (r5 == 0) goto L_0x0119;
            r5 = r3.height;
            if (r5 != 0) goto L_0x012e;
            r5 = r3.isUriPath();
            if (r5 != 0) goto L_0x012e;
            r5 = r3.path;
            r5 = com.slzhibo.library.utils.picker.PBitmapUtils.getImageWidthHeight(r5);
            r6 = r5[r4];
            r3.width = r6;
            r6 = 1;
            r5 = r5[r6];
            r3.height = r5;
            r1.add(r3);
            r3 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r3 = r3.preloadProvider;
            if (r3 == 0) goto L_0x014c;
            r3 = r1.size();
            r5 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r5 = r5.preloadSize;
            if (r3 != r5) goto L_0x014c;
            r3 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r3.notifyPreloadItem(r0, r1);
            goto L_0x014c;
            r3 = r0.isDestroyed();
            if (r3 != 0) goto L_0x016a;
            r3 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r3 = r3.cursor;
            r3 = r3.isClosed();
            if (r3 != 0) goto L_0x016a;
            r3 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r3 = r3.cursor;
            r3 = r3.moveToNext();
            if (r3 != 0) goto L_0x0035;
            r3 = 0;
            r5 = r2.size();
            if (r5 <= 0) goto L_0x019c;
            r3 = new com.slzhibo.library.utils.picker.ImageSet;
            r3.<init>();
            r5 = "-2";
            r3.id = r5;
            r5 = r2.get(r4);
            r5 = (com.slzhibo.library.model.HJProductContentEntity) r5;
            r5 = r5.path;
            r3.coverPath = r5;
            r4 = r2.get(r4);
            r4 = (com.slzhibo.library.model.HJProductContentEntity) r4;
            r3.cover = r4;
            r4 = r2.size();
            r3.count = r4;
            r3.imageItems = r2;
            r2 = com.slzhibo.library.R.string.fq_hj_str_folder_item_video;
            r2 = r0.getString(r2);
            r3.name = r2;
            r2 = com.slzhibo.library.utils.picker.MediaItemsDataSource.this;
            r2.notifyMediaItem(r0, r1, r3);
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.picker.MediaItemsDataSource.1.run():void");
        }
    };
    private ImageSet set;
    private Thread thread;

    public interface MediaItemPreloadProvider {
        void providerMediaItems(ArrayList<HJProductContentEntity> arrayList);
    }

    public interface MediaItemProvider {
        void providerMediaItems(ArrayList<HJProductContentEntity> arrayList, ImageSet imageSet);
    }

    public void onLoaderReset(@NonNull Loader<Cursor> loader) {
    }

    public MediaItemsDataSource setMimeTypeSet(Set<MimeType> set) {
        this.mimeTypeSet = set;
        return this;
    }

    public MediaItemsDataSource preloadSize(int i) {
        this.preloadSize = i;
        return this;
    }

    public void loadMediaItems(MediaItemProvider mediaItemProvider) {
        this.mediaItemProvider = mediaItemProvider;
        this.mLoaderManager.initLoader(2, null, this);
    }

    public static MediaItemsDataSource create(FragmentActivity fragmentActivity, ImageSet imageSet) {
        return new MediaItemsDataSource(fragmentActivity, imageSet);
    }

    private MediaItemsDataSource(FragmentActivity fragmentActivity, ImageSet imageSet) {
        this.set = imageSet;
        this.mContext = new WeakReference(fragmentActivity);
        this.mLoaderManager = LoaderManager.getInstance((LifecycleOwner) this.mContext.get());
    }

    @NonNull
    public Loader<Cursor> onCreateLoader(int i, Bundle bundle) {
        Context context = (Context) this.mContext.get();
        if (context == null) {
            return 0;
        }
        return MediaItemsLoader.newInstance(context, this.set, this.mimeTypeSet);
    }

    public void onLoadFinished(@NonNull Loader<Cursor> loader, Cursor cursor) {
        int i = 1;
        loader = ((FragmentActivity) this.mContext.get()) == null ? true : null;
        if (cursor != null) {
            i = 0;
        }
        if ((loader | i) == null) {
            if (cursor.isClosed() == null) {
                this.cursor = cursor;
                loader = this.thread;
                if (loader == null || loader.isAlive() == null) {
                    this.thread = new Thread(this.runnable);
                    this.thread.start();
                }
            }
        }
    }

    private void notifyPreloadItem(final FragmentActivity fragmentActivity, final ArrayList<HJProductContentEntity> arrayList) {
        fragmentActivity.runOnUiThread(new Runnable() {
            public void run() {
                if (!fragmentActivity.isDestroyed()) {
                    MediaItemsDataSource.this.preloadProvider.providerMediaItems(arrayList);
                    MediaItemsDataSource.this.preloadProvider = null;
                }
            }
        });
    }

    private void notifyMediaItem(final FragmentActivity fragmentActivity, final ArrayList<HJProductContentEntity> arrayList, final ImageSet imageSet) {
        fragmentActivity.runOnUiThread(new Runnable() {
            public void run() {
                if (!fragmentActivity.isDestroyed()) {
                    if (MediaItemsDataSource.this.mediaItemProvider != null) {
                        MediaItemsDataSource.this.mediaItemProvider.providerMediaItems(arrayList, imageSet);
                    }
                    if (MediaItemsDataSource.this.mLoaderManager != null) {
                        MediaItemsDataSource.this.mLoaderManager.destroyLoader(2);
                    }
                }
            }
        });
    }

    public void setPreloadProvider(MediaItemPreloadProvider mediaItemPreloadProvider) {
        this.preloadProvider = mediaItemPreloadProvider;
    }

    private long getLong(Cursor cursor, String str) {
        str = hasColumn(cursor, str);
        return str != -1 ? cursor.getLong(str) : null;
    }

    private int getInt(Cursor cursor, String str) {
        str = hasColumn(cursor, str);
        return str != -1 ? cursor.getInt(str) : null;
    }

    private String getString(Cursor cursor, String str) {
        str = hasColumn(cursor, str);
        return str != -1 ? cursor.getString(str) : "";
    }

    private int hasColumn(android.database.Cursor r1, java.lang.String r2) {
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
        r0 = this;
        r1 = r1.getColumnIndexOrThrow(r2);	 Catch:{ Exception -> 0x0005 }
        return r1;
    L_0x0005:
        r1 = -1;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.picker.MediaItemsDataSource.hasColumn(android.database.Cursor, java.lang.String):int");
    }
}
