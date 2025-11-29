package com.umeng.socialize.handler;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.umeng.socialize.PlatformConfig;
import com.umeng.socialize.ShareContent;
import com.umeng.socialize.UMAuthListener;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.bean.UmengErrorCode;
import com.umeng.socialize.editorpage.IEditor;
import com.umeng.socialize.net.C16387a;
import com.umeng.socialize.net.p430a.C16388a;
import com.umeng.socialize.net.p430a.C16389b;
import com.umeng.socialize.p418c.C16302a;
import com.umeng.socialize.p418c.C16310c;
import com.umeng.socialize.utils.C16504c;
import java.util.Map;
import java.util.Stack;

/* loaded from: classes5.dex */
public abstract class UMAPIShareHandler extends UMSSOHandler implements IEditor {

    /* renamed from: a */
    private Stack<StatHolder> f51086a = new Stack<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class StatHolder {

        /* renamed from: a */
        public ShareContent f51106a;

        /* renamed from: b */
        private UMShareListener f51107b;

        private StatHolder() {
        }
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: a */
    public void mo23132a(int i, int i2, Intent intent) {
        final StatHolder pop;
        if (i == mo23128e()) {
            if (i2 == 1000) {
                if (this.f51086a.isEmpty() || (pop = this.f51086a.pop()) == null) {
                    return;
                }
            } else if (intent == null || !intent.hasExtra(C16310c.f50906t)) {
                m23140b(i, i2, intent);
                return;
            } else if (!this.f51086a.empty()) {
                pop = this.f51086a.pop();
                final Bundle extras = intent.getExtras();
                if (i2 == -1) {
                    C16302a.m23289a(new Runnable() { // from class: com.umeng.socialize.handler.UMAPIShareHandler.1
                        @Override // java.lang.Runnable
                        public void run() {
                            UMAPIShareHandler.this.m23138c(UMAPIShareHandler.this.m23184a(pop.f51106a, extras), pop.f51107b);
                            C16504c.m22574c("act", "sent share request");
                        }
                    }, true);
                    return;
                } else if (pop.f51107b == null) {
                    return;
                }
            } else {
                return;
            }
            pop.f51107b.onCancel(m23136i());
        }
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: a */
    public void mo22464a(Context context, PlatformConfig.Platform platform) {
        super.mo22464a(context, platform);
    }

    @Override // com.umeng.socialize.handler.UMSSOHandler
    /* renamed from: a */
    public boolean mo22461a(final ShareContent shareContent, final UMShareListener uMShareListener) {
        if (mo22465a()) {
            m23139b(shareContent, uMShareListener);
            return false;
        }
        mo22448b(new UMAuthListener() { // from class: com.umeng.socialize.handler.UMAPIShareHandler.2
            @Override // com.umeng.socialize.UMAuthListener
            public void onCancel(SHARE_MEDIA share_media, int i) {
                uMShareListener.onCancel(share_media);
            }

            @Override // com.umeng.socialize.UMAuthListener
            public void onComplete(SHARE_MEDIA share_media, int i, Map<String, String> map) {
                C16302a.m23289a(new Runnable() { // from class: com.umeng.socialize.handler.UMAPIShareHandler.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        UMAPIShareHandler.this.m23139b(shareContent, uMShareListener);
                    }
                }, true);
            }

            @Override // com.umeng.socialize.UMAuthListener
            public void onError(SHARE_MEDIA share_media, int i, Throwable th) {
                uMShareListener.onError(share_media, th);
            }

            @Override // com.umeng.socialize.UMAuthListener
            public void onStart(SHARE_MEDIA share_media) {
                uMShareListener.onStart(share_media);
            }
        });
        return false;
    }

    /* renamed from: b */
    public abstract void m23140b(int i, int i2, Intent intent);

    /* renamed from: b */
    protected void m23139b(ShareContent shareContent, UMShareListener uMShareListener) {
        if (m23123m().isOpenShareEditActivity()) {
            StatHolder statHolder = new StatHolder();
            statHolder.f51106a = shareContent;
            statHolder.f51107b = uMShareListener;
            this.f51086a.push(statHolder);
            if (this.f51137Q.get() != null && !this.f51137Q.get().isFinishing()) {
                try {
                    Intent intent = new Intent(this.f51137Q.get(), Class.forName("com.umeng.socialize.editorpage.ShareActivity"));
                    intent.putExtras(m23185a(shareContent));
                    this.f51137Q.get().startActivityForResult(intent, mo23128e());
                } catch (ClassNotFoundException e) {
                    m23138c(shareContent, uMShareListener);
                    C16504c.m22578b("没有加入界面jar");
                    e.printStackTrace();
                }
            }
        } else {
            m23138c(shareContent, uMShareListener);
        }
    }

    /* renamed from: c */
    public void m23138c(final ShareContent shareContent, final UMShareListener uMShareListener) {
        Runnable runnable;
        final SHARE_MEDIA i = m23136i();
        String lowerCase = i.toString().toLowerCase();
        String g = m23137g();
        C16388a aVar = new C16388a(m23125k(), lowerCase, shareContent.mText);
        aVar.m23002a(shareContent.mMedia);
        aVar.m22997e(g);
        aVar.m22968a(0);
        final C16389b a = C16387a.m23003a(aVar);
        if (a == null) {
            runnable = new Runnable() { // from class: com.umeng.socialize.handler.UMAPIShareHandler.3
                @Override // java.lang.Runnable
                public void run() {
                    UMShareListener uMShareListener2 = uMShareListener;
                    SHARE_MEDIA share_media = i;
                    uMShareListener2.onError(share_media, new Throwable(UmengErrorCode.ShareFailed.getMessage() + "response is null"));
                }
            };
        } else if (!a.m22958b()) {
            C16302a.m23290a(new Runnable() { // from class: com.umeng.socialize.handler.UMAPIShareHandler.4
                @Override // java.lang.Runnable
                public void run() {
                    if (a.f51263g == 5027) {
                        UMAPIShareHandler.this.m23135j();
                        UMAPIShareHandler.this.mo22461a(shareContent, uMShareListener);
                        return;
                    }
                    UMShareListener uMShareListener2 = uMShareListener;
                    SHARE_MEDIA share_media = i;
                    uMShareListener2.onError(share_media, new Throwable(UmengErrorCode.ShareFailed.getMessage() + a.f51262f));
                }
            });
            return;
        } else {
            runnable = new Runnable() { // from class: com.umeng.socialize.handler.UMAPIShareHandler.5
                @Override // java.lang.Runnable
                public void run() {
                    uMShareListener.onResult(i);
                }
            };
        }
        C16302a.m23290a(runnable);
    }

    /* renamed from: g */
    public abstract String m23137g();

    /* renamed from: i */
    public abstract SHARE_MEDIA m23136i();

    /* renamed from: j */
    public abstract void m23135j();
}
