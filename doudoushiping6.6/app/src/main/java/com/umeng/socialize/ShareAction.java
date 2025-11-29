package com.umeng.socialize;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.media.C16382g;
import com.umeng.socialize.media.C16383h;
import com.umeng.socialize.media.C16384i;
import com.umeng.socialize.media.C16385j;
import com.umeng.socialize.media.C16386k;
import com.umeng.socialize.media.UMImage;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.shareboard.C16451a;
import com.umeng.socialize.shareboard.C16455b;
import com.umeng.socialize.shareboard.C16458d;
import com.umeng.socialize.utils.C16504c;
import com.umeng.socialize.utils.ShareBoardlistener;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes5.dex */
public class ShareAction {

    /* renamed from: e */
    private Activity f50682e;

    /* renamed from: l */
    private C16451a f50689l;

    /* renamed from: a */
    private ShareContent f50678a = new ShareContent();

    /* renamed from: b */
    private SHARE_MEDIA f50679b = null;

    /* renamed from: c */
    private UMShareListener f50680c = null;

    /* renamed from: d */
    private ShareBoardlistener f50681d = null;

    /* renamed from: f */
    private List<SHARE_MEDIA> f50683f = null;

    /* renamed from: g */
    private List<C16458d> f50684g = new ArrayList();

    /* renamed from: h */
    private List<ShareContent> f50685h = new ArrayList();

    /* renamed from: i */
    private List<UMShareListener> f50686i = new ArrayList();

    /* renamed from: j */
    private int f50687j = 80;

    /* renamed from: k */
    private View f50688k = null;

    /* renamed from: m */
    private ShareBoardlistener f50690m = new ShareBoardlistener() { // from class: com.umeng.socialize.ShareAction.1
        @Override // com.umeng.socialize.utils.ShareBoardlistener
        /* renamed from: a */
        public void mo22600a(C16458d dVar, SHARE_MEDIA share_media) {
            ShareAction.this.setPlatform(share_media);
            ShareAction.this.share();
        }
    };

    /* renamed from: n */
    private ShareBoardlistener f50691n = new ShareBoardlistener() { // from class: com.umeng.socialize.ShareAction.2
        @Override // com.umeng.socialize.utils.ShareBoardlistener
        /* renamed from: a */
        public void mo22600a(C16458d dVar, SHARE_MEDIA share_media) {
            int indexOf = ShareAction.this.f50683f.indexOf(share_media);
            int size = ShareAction.this.f50685h.size();
            if (size != 0) {
                ShareAction.this.f50678a = (ShareContent) (indexOf < size ? ShareAction.this.f50685h.get(indexOf) : ShareAction.this.f50685h.get(size - 1));
            }
            int size2 = ShareAction.this.f50686i.size();
            if (size2 != 0) {
                if (indexOf < size2) {
                    ShareAction shareAction = ShareAction.this;
                    shareAction.f50680c = (UMShareListener) shareAction.f50686i.get(indexOf);
                } else {
                    ShareAction shareAction2 = ShareAction.this;
                    shareAction2.f50680c = (UMShareListener) shareAction2.f50686i.get(size2 - 1);
                }
            }
            ShareAction.this.setPlatform(share_media);
            ShareAction.this.share();
        }
    };

    public ShareAction(Activity activity) {
        if (activity != null) {
            this.f50682e = (Activity) new WeakReference(activity).get();
        }
    }

    public static Rect locateView(View view) {
        int[] iArr = new int[2];
        if (view == null) {
            return null;
        }
        try {
            view.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            rect.left = iArr[0];
            rect.top = iArr[1];
            rect.right = rect.left + view.getWidth();
            rect.bottom = rect.top + view.getHeight();
            return rect;
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public ShareAction addButton(String str, String str2, String str3, String str4) {
        this.f50684g.add(SHARE_MEDIA.createSnsPlatform(str, str2, str3, str4, 0));
        return this;
    }

    public void close() {
        C16451a aVar = this.f50689l;
        if (aVar != null) {
            aVar.dismiss();
            this.f50689l = null;
        }
    }

    public SHARE_MEDIA getPlatform() {
        return this.f50679b;
    }

    public ShareContent getShareContent() {
        return this.f50678a;
    }

    public boolean getUrlValid() {
        ShareContent shareContent = this.f50678a;
        return shareContent == null || shareContent.mMedia == null || !(this.f50678a.mMedia instanceof C16385j) || this.f50678a.mMedia.mo23075b().startsWith("http");
    }

    public void open() {
        open(null);
    }

    public void open(C16455b bVar) {
        C16451a aVar;
        ShareBoardlistener shareBoardlistener;
        if (this.f50684g.size() != 0) {
            HashMap hashMap = new HashMap();
            hashMap.put("listener", this.f50680c);
            hashMap.put(C16398a.f51310e, this.f50678a);
            try {
                this.f50689l = new C16451a(this.f50682e, this.f50684g, bVar);
                if (this.f50681d == null) {
                    aVar = this.f50689l;
                    shareBoardlistener = this.f50691n;
                } else {
                    aVar = this.f50689l;
                    shareBoardlistener = this.f50681d;
                }
                aVar.m22766a(shareBoardlistener);
                this.f50689l.setFocusable(true);
                this.f50689l.setBackgroundDrawable(new BitmapDrawable());
                if (this.f50688k == null) {
                    this.f50688k = this.f50682e.getWindow().getDecorView();
                }
                this.f50689l.showAtLocation(this.f50688k, this.f50687j, 0, 0);
            } catch (Exception unused) {
                C16504c.m22578b("");
            }
        } else {
            this.f50684g.add(SHARE_MEDIA.WEIXIN.toSnsPlatform());
            this.f50684g.add(SHARE_MEDIA.WEIXIN_CIRCLE.toSnsPlatform());
            this.f50684g.add(SHARE_MEDIA.SINA.toSnsPlatform());
            this.f50684g.add(SHARE_MEDIA.QQ.toSnsPlatform());
            HashMap hashMap2 = new HashMap();
            hashMap2.put("listener", this.f50680c);
            hashMap2.put(C16398a.f51310e, this.f50678a);
            this.f50689l = new C16451a(this.f50682e, this.f50684g, bVar);
            ShareBoardlistener shareBoardlistener2 = this.f50681d;
            if (shareBoardlistener2 == null) {
                this.f50689l.m22766a(this.f50690m);
            } else {
                this.f50689l.m22766a(shareBoardlistener2);
            }
            this.f50689l.setFocusable(true);
            this.f50689l.setBackgroundDrawable(new BitmapDrawable());
            if (this.f50688k == null) {
                this.f50688k = this.f50682e.getWindow().getDecorView();
            }
            this.f50689l.showAtLocation(this.f50688k, 80, 0, 0);
        }
    }

    public ShareAction setCallback(UMShareListener uMShareListener) {
        this.f50680c = uMShareListener;
        return this;
    }

    @Deprecated
    public ShareAction setContentList(ShareContent... shareContentArr) {
        if (shareContentArr == null || Arrays.asList(shareContentArr).size() == 0) {
            ShareContent shareContent = new ShareContent();
            shareContent.mText = "empty";
            this.f50685h.add(shareContent);
        } else {
            this.f50685h = Arrays.asList(shareContentArr);
        }
        return this;
    }

    public ShareAction setDisplayList(SHARE_MEDIA... share_mediaArr) {
        this.f50683f = Arrays.asList(share_mediaArr);
        this.f50684g.clear();
        for (SHARE_MEDIA share_media : this.f50683f) {
            this.f50684g.add(share_media.toSnsPlatform());
        }
        return this;
    }

    @Deprecated
    public ShareAction setListenerList(UMShareListener... uMShareListenerArr) {
        this.f50686i = Arrays.asList(uMShareListenerArr);
        return this;
    }

    public ShareAction setPlatform(SHARE_MEDIA share_media) {
        this.f50679b = share_media;
        return this;
    }

    public ShareAction setShareContent(ShareContent shareContent) {
        this.f50678a = shareContent;
        return this;
    }

    public ShareAction setShareboardclickCallback(ShareBoardlistener shareBoardlistener) {
        this.f50681d = shareBoardlistener;
        return this;
    }

    public void share() {
        UMShareAPI.get(this.f50682e).doShare(this.f50682e, this, this.f50680c);
    }

    public ShareAction withApp(File file) {
        this.f50678a.app = file;
        return this;
    }

    public ShareAction withExtra(UMImage uMImage) {
        this.f50678a.mExtra = uMImage;
        return this;
    }

    public ShareAction withFile(File file) {
        this.f50678a.file = file;
        return this;
    }

    public ShareAction withFollow(String str) {
        this.f50678a.mFollow = str;
        return this;
    }

    public ShareAction withMedia(UMImage uMImage) {
        this.f50678a.mMedia = uMImage;
        return this;
    }

    public ShareAction withMedia(C16382g gVar) {
        this.f50678a.mMedia = gVar;
        return this;
    }

    public ShareAction withMedia(C16383h hVar) {
        this.f50678a.mMedia = hVar;
        return this;
    }

    public ShareAction withMedia(C16384i iVar) {
        this.f50678a.mMedia = iVar;
        return this;
    }

    public ShareAction withMedia(C16385j jVar) {
        this.f50678a.mMedia = jVar;
        return this;
    }

    public ShareAction withMedia(C16386k kVar) {
        this.f50678a.mMedia = kVar;
        return this;
    }

    public ShareAction withShareBoardDirection(View view, int i) {
        this.f50687j = i;
        this.f50688k = view;
        return this;
    }

    public ShareAction withSubject(String str) {
        this.f50678a.subject = str;
        return this;
    }

    public ShareAction withText(String str) {
        this.f50678a.mText = str;
        return this;
    }
}
