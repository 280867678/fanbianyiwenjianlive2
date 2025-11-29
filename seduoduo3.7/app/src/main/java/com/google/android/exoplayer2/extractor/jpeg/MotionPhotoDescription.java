package com.google.android.exoplayer2.extractor.jpeg;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import java.util.List;

/* loaded from: classes.dex */
public final class MotionPhotoDescription {

    /* renamed from: a */
    public final long f15206a;

    /* renamed from: b */
    public final List<ContainerItem> f15207b;

    /* loaded from: classes.dex */
    public static final class ContainerItem {

        /* renamed from: a */
        public final String f15208a;

        /* renamed from: b */
        public final String f15209b;

        /* renamed from: c */
        public final long f15210c;

        /* renamed from: d */
        public final long f15211d;

        public ContainerItem(String str, String str2, long j, long j2) {
            this.f15208a = str;
            this.f15209b = str2;
            this.f15210c = j;
            this.f15211d = j2;
        }
    }

    public MotionPhotoDescription(long j, List<ContainerItem> list) {
        this.f15206a = j;
        this.f15207b = list;
    }

    @Nullable
    /* renamed from: a */
    public MotionPhotoMetadata m29238a(long j) {
        long j2;
        if (this.f15207b.size() < 2) {
            return null;
        }
        long j3 = j;
        boolean z = false;
        long j4 = -1;
        long j5 = -1;
        long j6 = -1;
        long j7 = -1;
        for (int size = this.f15207b.size() - 1; size >= 0; size--) {
            ContainerItem containerItem = this.f15207b.get(size);
            boolean equals = "video/mp4".equals(containerItem.f15208a) | z;
            if (size == 0) {
                j2 = j3 - containerItem.f15211d;
                j3 = 0;
            } else {
                j3 -= containerItem.f15210c;
                j2 = j3;
            }
            if (!equals || j3 == j2) {
                z = equals;
            } else {
                j7 = j2 - j3;
                j6 = j3;
                z = false;
            }
            if (size == 0) {
                j5 = j2;
                j4 = j3;
            }
        }
        if (j6 == -1 || j7 == -1 || j4 == -1 || j5 == -1) {
            return null;
        }
        return new MotionPhotoMetadata(j4, j5, this.f15206a, j6, j7);
    }
}
