package androidx.work.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.work.Operation;
import androidx.work.impl.utils.p066a.SettableFuture;
import com.google.p157a.p158a.p159a.ListenableFuture;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.b */
/* loaded from: classes.dex */
public class OperationImpl implements Operation {

    /* renamed from: c */
    private final MutableLiveData<Operation.AbstractC1120a> f8150c = new MutableLiveData<>();

    /* renamed from: d */
    private final SettableFuture<Operation.AbstractC1120a.C1123c> f8151d = SettableFuture.m30579e();

    public OperationImpl() {
        m30817a(Operation.f8097b);
    }

    @Override // androidx.work.Operation
    @NonNull
    /* renamed from: b */
    public ListenableFuture<Operation.AbstractC1120a.C1123c> mo30816b() {
        return this.f8151d;
    }

    @Override // androidx.work.Operation
    @NonNull
    /* renamed from: a */
    public LiveData<Operation.AbstractC1120a> mo30818a() {
        return this.f8150c;
    }

    /* renamed from: a */
    public void m30817a(@NonNull Operation.AbstractC1120a aVar) {
        this.f8150c.mo33444a((MutableLiveData<Operation.AbstractC1120a>) aVar);
        if (aVar instanceof Operation.AbstractC1120a.C1123c) {
            this.f8151d.mo30581a((SettableFuture<Operation.AbstractC1120a.C1123c>) ((Operation.AbstractC1120a.C1123c) aVar));
        } else if (aVar instanceof Operation.AbstractC1120a.C1121a) {
            this.f8151d.mo30580a(((Operation.AbstractC1120a.C1121a) aVar).m30885a());
        }
    }
}
