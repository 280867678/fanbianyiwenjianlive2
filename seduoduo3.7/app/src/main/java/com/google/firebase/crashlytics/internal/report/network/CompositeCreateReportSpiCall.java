package com.google.firebase.crashlytics.internal.report.network;

import com.google.firebase.crashlytics.internal.report.model.CreateReportRequest;
import com.google.firebase.crashlytics.internal.report.model.Report;

/* loaded from: classes2.dex */
public class CompositeCreateReportSpiCall implements CreateReportSpiCall {

    /* renamed from: a */
    public final DefaultCreateReportSpiCall f27401a;

    /* renamed from: b */
    public final NativeCreateReportSpiCall f27402b;

    /* renamed from: com.google.firebase.crashlytics.internal.report.network.CompositeCreateReportSpiCall$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C40581 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f27403a = new int[Report.Type.values().length];

        static {
            try {
                f27403a[Report.Type.JAVA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27403a[Report.Type.NATIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public CompositeCreateReportSpiCall(DefaultCreateReportSpiCall defaultCreateReportSpiCall, NativeCreateReportSpiCall nativeCreateReportSpiCall) {
        this.f27401a = defaultCreateReportSpiCall;
        this.f27402b = nativeCreateReportSpiCall;
    }

    @Override // com.google.firebase.crashlytics.internal.report.network.CreateReportSpiCall
    /* renamed from: a */
    public boolean mo15713a(CreateReportRequest createReportRequest, boolean z) {
        int i = C40581.f27403a[createReportRequest.f27393c.getType().ordinal()];
        if (i == 1) {
            this.f27401a.mo15713a(createReportRequest, z);
            return true;
        } else if (i != 2) {
            return false;
        } else {
            this.f27402b.mo15713a(createReportRequest, z);
            return true;
        }
    }
}
