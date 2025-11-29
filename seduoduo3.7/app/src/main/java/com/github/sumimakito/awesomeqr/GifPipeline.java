package com.github.sumimakito.awesomeqr;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.waynejo.androidndkgif.GifDecoder;
import com.waynejo.androidndkgif.GifEncoder;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: GifPipeline.kt */
/* loaded from: classes.dex */
public final class GifPipeline {
    @Nullable

    /* renamed from: a */
    public File f13188a;
    @Nullable

    /* renamed from: b */
    public RectF f13189b;
    @Nullable

    /* renamed from: c */
    public String f13190c;

    /* renamed from: d */
    public GifDecoder f13191d;

    /* renamed from: e */
    public LinkedList<Bitmap> f13192e = new LinkedList<>();

    /* renamed from: f */
    public int f13193f;

    /* renamed from: a */
    public final void m31327a(@Nullable RectF rectF) {
        this.f13189b = rectF;
    }

    /* renamed from: b */
    public final void m31324b(@Nullable File file) {
        this.f13188a = file;
    }

    /* renamed from: c */
    public final boolean m31323c() {
        if (this.f13188a == null) {
            this.f13190c = "Output file is not yet set.";
            return false;
        } else if (this.f13192e.size() == 0) {
            this.f13190c = "Zero frames in the sequence.";
            return false;
        } else {
            try {
                GifEncoder gifEncoder = new GifEncoder();
                Bitmap first = this.f13192e.getFirst();
                Intrinsics.m3932a((Object) first, "frameSequence.first");
                int width = first.getWidth();
                Bitmap first2 = this.f13192e.getFirst();
                Intrinsics.m3932a((Object) first2, "frameSequence.first");
                int height = first2.getHeight();
                File file = this.f13188a;
                if (file != null) {
                    gifEncoder.m6308a(width, height, file.getAbsolutePath(), GifEncoder.EncodingType.ENCODING_TYPE_FAST);
                    while (!this.f13192e.isEmpty()) {
                        Bitmap removeFirst = this.f13192e.removeFirst();
                        GifDecoder gifDecoder = this.f13191d;
                        if (gifDecoder != null) {
                            gifEncoder.m6307a(removeFirst, gifDecoder.m6314a(0));
                        } else {
                            Intrinsics.m3927b();
                            throw null;
                        }
                    }
                    gifEncoder.m6309a();
                    return true;
                }
                Intrinsics.m3927b();
                throw null;
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                this.f13190c = "FileNotFoundException. See stacktrace for more information.";
                return false;
            }
        }
    }

    @Nullable
    /* renamed from: a */
    public final String m31329a() {
        return this.f13190c;
    }

    @Nullable
    /* renamed from: b */
    public final Bitmap m31325b() {
        GifDecoder gifDecoder = this.f13191d;
        if (gifDecoder == null) {
            Intrinsics.m3927b();
            throw null;
        } else if (gifDecoder.m6315a() == 0) {
            this.f13190c = "GIF contains zero frames.";
            return null;
        } else if (this.f13189b == null) {
            this.f13190c = "No cropping rect provided.";
            return null;
        } else {
            int i = this.f13193f;
            GifDecoder gifDecoder2 = this.f13191d;
            if (gifDecoder2 == null) {
                Intrinsics.m3927b();
                throw null;
            } else if (i >= gifDecoder2.m6315a()) {
                return null;
            } else {
                GifDecoder gifDecoder3 = this.f13191d;
                if (gifDecoder3 != null) {
                    Bitmap b = gifDecoder3.m6310b(this.f13193f);
                    this.f13193f++;
                    RectF rectF = this.f13189b;
                    if (rectF == null) {
                        return b;
                    }
                    if (rectF != null) {
                        int round = Math.round(rectF.left);
                        RectF rectF2 = this.f13189b;
                        if (rectF2 != null) {
                            int round2 = Math.round(rectF2.top);
                            RectF rectF3 = this.f13189b;
                            if (rectF3 != null) {
                                int round3 = Math.round(rectF3.width());
                                RectF rectF4 = this.f13189b;
                                if (rectF4 != null) {
                                    Bitmap createBitmap = Bitmap.createBitmap(b, round, round2, round3, Math.round(rectF4.height()));
                                    b.recycle();
                                    return createBitmap;
                                }
                                Intrinsics.m3927b();
                                throw null;
                            }
                            Intrinsics.m3927b();
                            throw null;
                        }
                        Intrinsics.m3927b();
                        throw null;
                    }
                    Intrinsics.m3927b();
                    throw null;
                }
                Intrinsics.m3927b();
                throw null;
            }
        }
    }

    /* renamed from: a */
    public final boolean m31326a(@NotNull File file) {
        Intrinsics.m3921d(file, "file");
        if (!file.exists()) {
            this.f13190c = "ENOENT: File does not exist.";
            return false;
        } else if (file.isDirectory()) {
            this.f13190c = "EISDIR: Target is a directory.";
            return false;
        } else {
            this.f13191d = new GifDecoder();
            GifDecoder gifDecoder = this.f13191d;
            if (gifDecoder == null) {
                Intrinsics.m3927b();
                throw null;
            } else if (gifDecoder.m6311a(file.getAbsolutePath())) {
                return true;
            } else {
                this.f13190c = "Failed to decode input file as GIF.";
                return false;
            }
        }
    }

    /* renamed from: a */
    public final void m31328a(@NotNull Bitmap bitmap) {
        Intrinsics.m3921d(bitmap, "bitmap");
        this.f13192e.addLast(bitmap);
    }
}
