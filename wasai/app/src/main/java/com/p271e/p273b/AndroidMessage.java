package com.p271e.p273b;

import android.os.Parcel;
import android.os.Parcelable;
import com.p271e.p273b.Message;
import com.p271e.p273b.Message.AbstractC3006a;
import java.io.IOException;
import java.lang.reflect.Array;
import p462d.ByteString;

/* renamed from: com.e.b.a */
/* loaded from: classes.dex */
public abstract class AndroidMessage<M extends Message<M, B>, B extends Message.AbstractC3006a<M, B>> extends Message<M, B> implements Parcelable {
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* renamed from: a */
    public static <E> Parcelable.Creator<E> m10039a(ProtoAdapter<E> fVar) {
        return new C3003a(fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AndroidMessage(ProtoAdapter<M> fVar, ByteString fVar2) {
        super(fVar, fVar2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByteArray(m10027b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AndroidMessage.java */
    /* renamed from: com.e.b.a$a */
    /* loaded from: classes.dex */
    public static final class C3003a<M> implements Parcelable.Creator<M> {

        /* renamed from: a */
        private final ProtoAdapter<M> f14816a;

        C3003a(ProtoAdapter<M> fVar) {
            this.f14816a = fVar;
        }

        @Override // android.os.Parcelable.Creator
        public M createFromParcel(Parcel parcel) {
            try {
                return this.f14816a.m10017a(parcel.createByteArray());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // android.os.Parcelable.Creator
        public M[] newArray(int i) {
            return (M[]) ((Object[]) Array.newInstance(this.f14816a.f14849a, i));
        }
    }
}
