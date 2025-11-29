package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.signature.ObjectKey;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class GifFrameLoader {

    /* renamed from: a */
    public final GifDecoder f12079a;

    /* renamed from: b */
    public final Handler f12080b;

    /* renamed from: c */
    public final List<FrameCallback> f12081c;

    /* renamed from: d */
    public final RequestManager f12082d;

    /* renamed from: e */
    public final BitmapPool f12083e;

    /* renamed from: f */
    public boolean f12084f;

    /* renamed from: g */
    public boolean f12085g;

    /* renamed from: h */
    public boolean f12086h;

    /* renamed from: i */
    public RequestBuilder<Bitmap> f12087i;

    /* renamed from: j */
    public DelayTarget f12088j;

    /* renamed from: k */
    public boolean f12089k;

    /* renamed from: l */
    public DelayTarget f12090l;

    /* renamed from: m */
    public Bitmap f12091m;

    /* renamed from: n */
    public Transformation<Bitmap> f12092n;

    /* renamed from: o */
    public DelayTarget f12093o;
    @Nullable

    /* renamed from: p */
    public OnEveryFrameListener f12094p;

    /* renamed from: q */
    public int f12095q;

    /* renamed from: r */
    public int f12096r;

    /* renamed from: s */
    public int f12097s;

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static class DelayTarget extends CustomTarget<Bitmap> {

        /* renamed from: d */
        public final Handler f12098d;

        /* renamed from: e */
        public final int f12099e;

        /* renamed from: f */
        public final long f12100f;

        /* renamed from: g */
        public Bitmap f12101g;

        public DelayTarget(Handler handler, int i, long j) {
            this.f12098d = handler;
            this.f12099e = i;
            this.f12100f = j;
        }

        @Override // com.bumptech.glide.request.target.Target
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo32050a(@NonNull Object obj, @Nullable Transition transition) {
            m32381a((Bitmap) obj, (Transition<? super Bitmap>) transition);
        }

        @Override // com.bumptech.glide.request.target.Target
        /* renamed from: b */
        public void mo32146b(@Nullable Drawable drawable) {
            this.f12101g = null;
        }

        /* renamed from: d */
        public Bitmap m32380d() {
            return this.f12101g;
        }

        /* renamed from: a */
        public void m32381a(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
            this.f12101g = bitmap;
            this.f12098d.sendMessageAtTime(this.f12098d.obtainMessage(1, this), this.f12100f);
        }
    }

    /* loaded from: classes.dex */
    public interface FrameCallback {
        /* renamed from: a */
        void mo32379a();
    }

    /* loaded from: classes.dex */
    private class FrameLoaderCallback implements Handler.Callback {
        public FrameLoaderCallback() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                GifFrameLoader.this.m32397a((DelayTarget) message.obj);
                return true;
            } else if (i != 2) {
                return false;
            } else {
                GifFrameLoader.this.f12082d.m33142a((DelayTarget) message.obj);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public interface OnEveryFrameListener {
        /* renamed from: a */
        void m32378a();
    }

    public GifFrameLoader(Glide glide, GifDecoder gifDecoder, int i, int i2, Transformation<Bitmap> transformation, Bitmap bitmap) {
        this(glide.m33204c(), Glide.m33201d(glide.m33200e()), gifDecoder, null, m32399a(Glide.m33201d(glide.m33200e()), i, i2), transformation, bitmap);
    }

    /* renamed from: g */
    public static Key m32389g() {
        return new ObjectKey(Double.valueOf(Math.random()));
    }

    /* renamed from: a */
    public void m32398a(Transformation<Bitmap> transformation, Bitmap bitmap) {
        Preconditions.m32081a(transformation);
        this.f12092n = transformation;
        Preconditions.m32081a(bitmap);
        this.f12091m = bitmap;
        this.f12087i = this.f12087i.mo14614a((BaseRequestOptions<?>) new RequestOptions().mo14617a(transformation));
        this.f12095q = Util.m32069a(bitmap);
        this.f12096r = bitmap.getWidth();
        this.f12097s = bitmap.getHeight();
    }

    /* renamed from: b */
    public void m32394b(FrameCallback frameCallback) {
        this.f12081c.remove(frameCallback);
        if (this.f12081c.isEmpty()) {
            m32382n();
        }
    }

    /* renamed from: c */
    public Bitmap m32393c() {
        DelayTarget delayTarget = this.f12088j;
        return delayTarget != null ? delayTarget.m32380d() : this.f12091m;
    }

    /* renamed from: d */
    public int m32392d() {
        DelayTarget delayTarget = this.f12088j;
        if (delayTarget != null) {
            return delayTarget.f12099e;
        }
        return -1;
    }

    /* renamed from: e */
    public Bitmap m32391e() {
        return this.f12091m;
    }

    /* renamed from: f */
    public int m32390f() {
        return this.f12079a.mo33048b();
    }

    /* renamed from: h */
    public int m32388h() {
        return this.f12097s;
    }

    /* renamed from: i */
    public int m32387i() {
        return this.f12079a.mo33042f() + this.f12095q;
    }

    /* renamed from: j */
    public int m32386j() {
        return this.f12096r;
    }

    /* renamed from: k */
    public final void m32385k() {
        if (this.f12084f && !this.f12085g) {
            if (this.f12086h) {
                Preconditions.m32077a(this.f12093o == null, "Pending target must be null when starting from the first frame");
                this.f12079a.mo33044d();
                this.f12086h = false;
            }
            DelayTarget delayTarget = this.f12093o;
            if (delayTarget != null) {
                this.f12093o = null;
                m32397a(delayTarget);
                return;
            }
            this.f12085g = true;
            long uptimeMillis = SystemClock.uptimeMillis() + this.f12079a.mo33046c();
            this.f12079a.advance();
            this.f12090l = new DelayTarget(this.f12080b, this.f12079a.mo33043e(), uptimeMillis);
            this.f12087i.mo14614a((BaseRequestOptions<?>) RequestOptions.m32225b(m32389g())).mo14611a(this.f12079a).m33152a((RequestBuilder<Bitmap>) this.f12090l);
        }
    }

    /* renamed from: l */
    public final void m32384l() {
        Bitmap bitmap = this.f12091m;
        if (bitmap != null) {
            this.f12083e.mo32526a(bitmap);
            this.f12091m = null;
        }
    }

    /* renamed from: m */
    public final void m32383m() {
        if (!this.f12084f) {
            this.f12084f = true;
            this.f12089k = false;
            m32385k();
        }
    }

    /* renamed from: n */
    public final void m32382n() {
        this.f12084f = false;
    }

    /* renamed from: b */
    public ByteBuffer m32395b() {
        return this.f12079a.getData().asReadOnlyBuffer();
    }

    public GifFrameLoader(BitmapPool bitmapPool, RequestManager requestManager, GifDecoder gifDecoder, Handler handler, RequestBuilder<Bitmap> requestBuilder, Transformation<Bitmap> transformation, Bitmap bitmap) {
        this.f12081c = new ArrayList();
        this.f12082d = requestManager;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new FrameLoaderCallback()) : handler;
        this.f12083e = bitmapPool;
        this.f12080b = handler;
        this.f12087i = requestBuilder;
        this.f12079a = gifDecoder;
        m32398a(transformation, bitmap);
    }

    /* renamed from: a */
    public void m32396a(FrameCallback frameCallback) {
        if (this.f12089k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        } else if (!this.f12081c.contains(frameCallback)) {
            boolean isEmpty = this.f12081c.isEmpty();
            this.f12081c.add(frameCallback);
            if (isEmpty) {
                m32383m();
            }
        } else {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
    }

    /* renamed from: a */
    public void m32400a() {
        this.f12081c.clear();
        m32384l();
        m32382n();
        DelayTarget delayTarget = this.f12088j;
        if (delayTarget != null) {
            this.f12082d.m33142a(delayTarget);
            this.f12088j = null;
        }
        DelayTarget delayTarget2 = this.f12090l;
        if (delayTarget2 != null) {
            this.f12082d.m33142a(delayTarget2);
            this.f12090l = null;
        }
        DelayTarget delayTarget3 = this.f12093o;
        if (delayTarget3 != null) {
            this.f12082d.m33142a(delayTarget3);
            this.f12093o = null;
        }
        this.f12079a.clear();
        this.f12089k = true;
    }

    @VisibleForTesting
    /* renamed from: a */
    public void m32397a(DelayTarget delayTarget) {
        OnEveryFrameListener onEveryFrameListener = this.f12094p;
        if (onEveryFrameListener != null) {
            onEveryFrameListener.m32378a();
        }
        this.f12085g = false;
        if (this.f12089k) {
            this.f12080b.obtainMessage(2, delayTarget).sendToTarget();
        } else if (this.f12084f) {
            if (delayTarget.m32380d() != null) {
                m32384l();
                DelayTarget delayTarget2 = this.f12088j;
                this.f12088j = delayTarget;
                for (int size = this.f12081c.size() - 1; size >= 0; size--) {
                    this.f12081c.get(size).mo32379a();
                }
                if (delayTarget2 != null) {
                    this.f12080b.obtainMessage(2, delayTarget2).sendToTarget();
                }
            }
            m32385k();
        } else if (this.f12086h) {
            this.f12080b.obtainMessage(2, delayTarget).sendToTarget();
        } else {
            this.f12093o = delayTarget;
        }
    }

    /* renamed from: a */
    public static RequestBuilder<Bitmap> m32399a(RequestManager requestManager, int i, int i2) {
        return requestManager.mo14602d().mo14614a((BaseRequestOptions<?>) RequestOptions.m32224b(DiskCacheStrategy.f11560b).mo14606b(true).mo14609a(true).mo14607b(i, i2));
    }
}
