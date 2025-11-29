package androidx.work.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.work.Operation;
import androidx.work.impl.utils.p068a.SettableFuture;
import com.google.p177a.p178a.p179a.ListenableFuture;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.c */
/* loaded from: classes.dex */
public class OperationImpl implements Operation {

    /* renamed from: c */
    private final MutableLiveData<Operation.AbstractC1414a> f9755c = new MutableLiveData<>();

    /* renamed from: d */
    private final SettableFuture<Operation.AbstractC1414a.C1417c> f9756d = SettableFuture.m34490e();

    public OperationImpl() {
        m34633a(Operation.f10052b);
    }

    @Override // androidx.work.Operation
    @NonNull
    /* renamed from: b */
    public ListenableFuture<Operation.AbstractC1414a.C1417c> mo34405b() {
        return this.f9756d;
    }

    @Override // androidx.work.Operation
    @NonNull
    /* renamed from: a */
    public LiveData<Operation.AbstractC1414a> mo34406a() {
        return this.f9755c;
    }

    /* renamed from: a */
    public void m34633a(@NonNull Operation.AbstractC1414a aVar) {
        this.f9755c.mo37125a((MutableLiveData<Operation.AbstractC1414a>) aVar);
        if (aVar instanceof Operation.AbstractC1414a.C1417c) {
            this.f9756d.mo34492a((SettableFuture<Operation.AbstractC1414a.C1417c>) ((Operation.AbstractC1414a.C1417c) aVar));
        } else if (aVar instanceof Operation.AbstractC1414a.C1415a) {
            this.f9756d.mo34491a(((Operation.AbstractC1414a.C1415a) aVar).m34404a());
        }
    }
}
