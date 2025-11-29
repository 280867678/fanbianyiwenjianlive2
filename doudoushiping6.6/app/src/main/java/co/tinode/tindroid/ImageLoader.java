package co.tinode.tindroid;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.util.LruCache;
import android.widget.ImageView;
import co.tinode.tindroid.widgets.RoundImageDrawable;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public abstract class ImageLoader {

    /* renamed from: co.tinode.tindroid.ImageLoader$1 */
    /* loaded from: classes2.dex */
    public class C12061 extends LruCache<String, Bitmap> {
        public C12061(int i) {
            super(i);
        }

        public int sizeOf(@AbstractC0208af String str, @AbstractC0208af Bitmap bitmap) {
            int byteCount = bitmap.getByteCount() / 1024;
            if (byteCount == 0) {
                return 1;
            }
            return byteCount;
        }
    }

    /* loaded from: classes2.dex */
    public static class AsyncDrawable extends BitmapDrawable {
        public final WeakReference<BitmapWorkerTask> bitmapWorkerTaskReference;

        public AsyncDrawable(Resources resources, Bitmap bitmap, BitmapWorkerTask bitmapWorkerTask) {
            super(resources, bitmap);
            this.bitmapWorkerTaskReference = new WeakReference<>(bitmapWorkerTask);
        }

        public BitmapWorkerTask getBitmapWorkerTask() {
            return this.bitmapWorkerTaskReference.get();
        }
    }

    /* loaded from: classes2.dex */
    public class BitmapWorkerTask extends AsyncTask<Object, Void, Bitmap> {
        public Object mData;
        public final WeakReference<ImageView> mImageViewReference;

        public BitmapWorkerTask(ImageView imageView) {
            this.mImageViewReference = new WeakReference<>(imageView);
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x001e A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x001d A[RETURN] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private android.widget.ImageView getAttachedImageView() {
            /*
                r4 = this;
                java.lang.ref.WeakReference<android.widget.ImageView> r0 = r4.mImageViewReference
                java.lang.Object r0 = r0.get()
                android.widget.ImageView r0 = (android.widget.ImageView) r0
                r1 = 0
                if (r0 == 0) goto L1a
                android.graphics.drawable.Drawable r2 = r0.getDrawable()
                boolean r3 = r2 instanceof co.tinode.tindroid.ImageLoader.AsyncDrawable
                if (r3 == 0) goto L1a
                co.tinode.tindroid.ImageLoader$AsyncDrawable r2 = (co.tinode.tindroid.ImageLoader.AsyncDrawable) r2
                co.tinode.tindroid.ImageLoader$BitmapWorkerTask r2 = r2.getBitmapWorkerTask()
                goto L1b
            L1a:
                r2 = r1
            L1b:
                if (r4 != r2) goto L1e
                return r0
            L1e:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: co.tinode.tindroid.ImageLoader.BitmapWorkerTask.getAttachedImageView():android.widget.ImageView");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.AsyncTask
        public Bitmap doInBackground(Object... objArr) {
            Object obj = objArr[0];
            this.mData = obj;
            String.valueOf(obj);
            throw null;
        }

        public void onCancelled(Bitmap bitmap) {
            super.onCancelled((BitmapWorkerTask) bitmap);
            throw null;
        }

        public void onPostExecute(Bitmap bitmap) {
            if (isCancelled()) {
                bitmap = null;
            }
            ImageView attachedImageView = getAttachedImageView();
            if (bitmap != null && attachedImageView != null) {
                attachedImageView.setImageDrawable(new RoundImageDrawable(bitmap));
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class RetainFragment extends Fragment {
        public Object mObject;

        public Object getObject() {
            return this.mObject;
        }

        @Override // android.support.p019v4.app.Fragment
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            setRetainInstance(true);
        }

        public void saveObject(Object obj) {
            this.mObject = obj;
        }
    }
}
