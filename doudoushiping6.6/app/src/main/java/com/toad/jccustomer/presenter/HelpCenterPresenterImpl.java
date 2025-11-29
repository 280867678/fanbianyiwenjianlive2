package com.toad.jccustomer.presenter;

import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.model.MsgServerData;
import co.tinode.tinodesdk.model.MsgServerMeta;
import co.tinode.tinodesdk.p041db.StoredMessage;
import com.toad.jccustomer.JCCustomerInterface;
import com.toad.jccustomer.view.HelpCenterActivity;
import com.toad.jccustomer.view.WaitActivity;
import org.json.JSONObject;
import p477jc.customer.p480b.AbstractC18824g;
import p477jc.customer.p480b.C18825h;
import p477jc.customer.p481c.AbstractC18837h;
import p477jc.customer.p482d.AbstractC18847e;
import p477jc.customer.p482d.AbstractC18852j;

/* loaded from: classes5.dex */
public class HelpCenterPresenterImpl extends Tinode.EventListener implements JCCustomerInterface.HelpCenterUnreadInterface, AbstractC18837h {

    /* renamed from: a */
    public AbstractC18847e f48661a;

    /* renamed from: b */
    public AbstractC18852j f48662b;

    /* renamed from: c */
    public AbstractC18824g f48663c = new C18825h();

    /* renamed from: com.toad.jccustomer.presenter.HelpCenterPresenterImpl$3 */
    /* loaded from: classes5.dex */
    public class C140993 extends RequestCallback {
        public C140993() {
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onFailure(int i, String str, ResponseBean responseBean) {
            JCCoreApplication.showJcToast(str);
            ((WaitActivity) HelpCenterPresenterImpl.this.f48662b).m25288b();
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onSuccess(ResponseBean responseBean) {
            ((WaitActivity) HelpCenterPresenterImpl.this.f48662b).m25288b();
            JCCustomerInterface.getInstance().stopWait();
            WaitActivity waitActivity = (WaitActivity) HelpCenterPresenterImpl.this.f48662b;
            if (waitActivity != null) {
                JCCustomerInterface.getInstance().startFeedbackActivity(waitActivity);
                ((WaitActivity) HelpCenterPresenterImpl.this.f48662b).m25289a();
                return;
            }
            throw null;
        }
    }

    public HelpCenterPresenterImpl(AbstractC18847e eVar) {
        this.f48661a = eVar;
        JCCustomerInterface.getInstance().setHelpCenterUnreadInterface(this);
    }

    public HelpCenterPresenterImpl(AbstractC18852j jVar) {
        this.f48662b = jVar;
    }

    /* renamed from: a */
    public int m25361a(String str) {
        JSONObject parJson = JCCoreHttpInterface.parJson(str);
        if (parJson == null) {
            return 0;
        }
        try {
            if (parJson.isNull("msgType")) {
                return 0;
            }
            return parJson.getInt("msgType");
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: a */
    public void m25362a() {
        final WaitActivity waitActivity = (WaitActivity) this.f48662b;
        if (waitActivity != null) {
            waitActivity.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.WaitActivity.5
                @Override // java.lang.Runnable
                public void run() {
                    WaitActivity.this.showWaitDialog();
                }
            });
            AbstractC18824g gVar = this.f48663c;
            RequestCallback requestCallback = new RequestCallback() { // from class: com.toad.jccustomer.presenter.HelpCenterPresenterImpl.2
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i, String str, ResponseBean responseBean) {
                    JCCoreApplication.showJcToast(str);
                    ((WaitActivity) HelpCenterPresenterImpl.this.f48662b).m25288b();
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    ((WaitActivity) HelpCenterPresenterImpl.this.f48662b).m25288b();
                    JCCustomerInterface.getInstance().stopWait();
                    ((WaitActivity) HelpCenterPresenterImpl.this.f48662b).m25289a();
                }
            };
            C18825h hVar = (C18825h) gVar;
            if (hVar != null) {
                hVar.getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.DELETE, "/application/api/work/queue/delete", null)).mo8430a(requestCallback);
                return;
            }
            throw null;
        }
        throw null;
    }

    @Override // co.tinode.tinodesdk.Tinode.EventListener
    public void onDataMessage(MsgServerData msgServerData) {
        super.onDataMessage(msgServerData);
        if (new StoredMessage(msgServerData).msgType == 25) {
            JCCustomerInterface.getInstance().getServiceUnread(null);
            return;
        }
        onUnreadServiceChange();
        onUnreadWorkorderRecordChange();
    }

    @Override // co.tinode.tinodesdk.Tinode.EventListener
    public void onMetaMessage(MsgServerMeta msgServerMeta) {
        super.onMetaMessage(msgServerMeta);
        onUnreadServiceChange();
        onUnreadWorkorderRecordChange();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    @Override // co.tinode.tinodesdk.Tinode.EventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onPresMessage(co.tinode.tinodesdk.model.MsgServerPres r8) {
        /*
            r7 = this;
            super.onPresMessage(r8)
            java.lang.String r0 = r8.workOrderId
            r1 = 31
            r2 = 29
            r3 = 0
            r4 = 24
            java.lang.String r5 = ""
            java.lang.String r6 = "FK"
            if (r0 == 0) goto L1c
            boolean r0 = r0.startsWith(r6)
            if (r0 == 0) goto L1c
        L18:
            r7.onUnreadWorkorderRecordChange()
            goto L3a
        L1c:
            co.tinode.tinodesdk.model.Drafty r0 = r8.content
            if (r0 == 0) goto L23
            java.lang.String r0 = r0.txt
            goto L24
        L23:
            r0 = r5
        L24:
            int r0 = r7.m25361a(r0)
            if (r0 == r4) goto L33
            if (r0 == r2) goto L33
            if (r0 != r1) goto L2f
            goto L33
        L2f:
            r7.onUnreadServiceChange()
            goto L18
        L33:
            com.toad.jccustomer.JCCustomerInterface r0 = com.toad.jccustomer.JCCustomerInterface.getInstance()
            r0.getServiceUnread(r3)
        L3a:
            java.lang.String r0 = r8.workOrderId
            if (r0 == 0) goto L48
            boolean r0 = r0.startsWith(r6)
            if (r0 == 0) goto L48
        L44:
            r7.onUnreadWorkorderRecordChange()
            goto L64
        L48:
            co.tinode.tinodesdk.model.Drafty r8 = r8.content
            if (r8 == 0) goto L4e
            java.lang.String r5 = r8.txt
        L4e:
            int r8 = r7.m25361a(r5)
            if (r8 == r4) goto L5d
            if (r8 == r2) goto L5d
            if (r8 != r1) goto L59
            goto L5d
        L59:
            r7.onUnreadServiceChange()
            goto L44
        L5d:
            com.toad.jccustomer.JCCustomerInterface r8 = com.toad.jccustomer.JCCustomerInterface.getInstance()
            r8.getServiceUnread(r3)
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.toad.jccustomer.presenter.HelpCenterPresenterImpl.onPresMessage(co.tinode.tinodesdk.model.MsgServerPres):void");
    }

    @Override // com.toad.jccustomer.JCCustomerInterface.HelpCenterUnreadInterface
    public void onUnreadServiceChange() {
        if (this.f48661a != null) {
            int unreadAdvisory = JCCustomerInterface.getInstance().getUnreadAdvisory();
            HelpCenterActivity helpCenterActivity = (HelpCenterActivity) this.f48661a;
            if (helpCenterActivity != null) {
                helpCenterActivity.runOnUiThread(new HelpCenterActivity.RunnableC142116(unreadAdvisory));
                return;
            }
            throw null;
        }
    }

    @Override // com.toad.jccustomer.JCCustomerInterface.HelpCenterUnreadInterface
    public void onUnreadWorkorderRecordChange() {
        if (this.f48661a != null) {
            int unreadWorkorderRecord = JCCustomerInterface.getInstance().getUnreadWorkorderRecord();
            HelpCenterActivity helpCenterActivity = (HelpCenterActivity) this.f48661a;
            if (helpCenterActivity != null) {
                helpCenterActivity.runOnUiThread(new HelpCenterActivity.RunnableC142127(unreadWorkorderRecord));
                return;
            }
            throw null;
        }
    }
}
