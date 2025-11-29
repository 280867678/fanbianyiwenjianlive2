package com.tomatolive.library.utils;

import android.text.TextUtils;
import com.opensource.svgaplayer.AbstractC11164c;
import com.opensource.svgaplayer.C11166e;
import com.opensource.svgaplayer.C11175f;
import com.opensource.svgaplayer.C11180g;
import com.opensource.svgaplayer.C11190i;
import com.opensource.svgaplayer.SVGAImageView;
import com.tomatolive.library.download.ResHotLoadManager;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p471f.C17800b;
import java.io.InputStream;

/* loaded from: classes5.dex */
public class SvgaUtils {
    public static void playHotLoadRes(final String str, final SVGAImageView sVGAImageView, final C11180g gVar) {
        if (!TextUtils.isEmpty(str) && sVGAImageView != null && gVar != null) {
            if (!FileUtils.isExist(str)) {
                ResHotLoadManager.getInstance().reLoad();
                return;
            }
            try {
                AbstractC18590z.m15369a(true).m15073u(new AbstractC17774h() { // from class: com.tomatolive.library.utils.-$$Lambda$SvgaUtils$eIgMVbruBR_0L0BzIXNRZ8SSrXk
                    @Override // io.reactivex.p468c.AbstractC17774h
                    public final Object apply(Object obj) {
                        InputStream sVGAFileInputStream;
                        Boolean bool = (Boolean) obj;
                        sVGAFileInputStream = FileUtils.getSVGAFileInputStream(str);
                        return sVGAFileInputStream;
                    }
                }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<InputStream>() { // from class: com.tomatolive.library.utils.SvgaUtils.1
                    public void accept(InputStream inputStream) {
                        if (inputStream != null) {
                            C11180g.this.m34356a(inputStream, str, new C11180g.AbstractC11184c() { // from class: com.tomatolive.library.utils.SvgaUtils.1.1
                                @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
                                public void onError() {
                                }

                                @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
                                public void onComplete(C11190i iVar) {
                                    sVGAImageView.setVisibility(0);
                                    sVGAImageView.setVideoItem(iVar);
                                    sVGAImageView.m34533b();
                                }
                            }, true);
                        }
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void playHotLoadRes(final String str, final SVGAImageView sVGAImageView, final C11180g gVar, final AbstractC11164c cVar) {
        if (TextUtils.isEmpty(str)) {
            if (cVar != null) {
                cVar.onFinished();
            }
        } else if (sVGAImageView != null && gVar != null) {
            if (!FileUtils.isExist(str)) {
                if (cVar != null) {
                    cVar.onFinished();
                }
                ResHotLoadManager.getInstance().reLoad();
                return;
            }
            try {
                AbstractC18590z.m15369a(true).m15073u(new AbstractC17774h() { // from class: com.tomatolive.library.utils.-$$Lambda$SvgaUtils$8jdMH8rT3NkGnRyg37qUiuMdRpA
                    @Override // io.reactivex.p468c.AbstractC17774h
                    public final Object apply(Object obj) {
                        InputStream sVGAFileInputStream;
                        Boolean bool = (Boolean) obj;
                        sVGAFileInputStream = FileUtils.getSVGAFileInputStream(str);
                        return sVGAFileInputStream;
                    }
                }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<InputStream>() { // from class: com.tomatolive.library.utils.SvgaUtils.2
                    public void accept(InputStream inputStream) {
                        if (inputStream != null) {
                            C11180g.this.m34356a(inputStream, str, new C11180g.AbstractC11184c() { // from class: com.tomatolive.library.utils.SvgaUtils.2.1
                                @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
                                public void onError() {
                                    if (cVar != null) {
                                        cVar.onFinished();
                                    }
                                }

                                @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
                                public void onComplete(C11190i iVar) {
                                    sVGAImageView.setVisibility(0);
                                    sVGAImageView.setVideoItem(iVar);
                                    sVGAImageView.m34533b();
                                }
                            }, true);
                        }
                    }

                    @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                    public void onError(Throwable th) {
                        super.onError(th);
                        AbstractC11164c cVar2 = cVar;
                        if (cVar2 != null) {
                            cVar2.onFinished();
                        }
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void playAssetRes(String str, final SVGAImageView sVGAImageView, C11180g gVar) {
        if (!TextUtils.isEmpty(str) && sVGAImageView != null && gVar != null) {
            gVar.m34353a(str, new C11180g.AbstractC11184c() { // from class: com.tomatolive.library.utils.SvgaUtils.3
                @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
                public void onError() {
                }

                @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
                public void onComplete(C11190i iVar) {
                    SVGAImageView.this.setVisibility(0);
                    SVGAImageView.this.setImageDrawable(new C11166e(iVar));
                    SVGAImageView.this.m34533b();
                }
            });
        }
    }

    public static void playAssetRes(String str, final SVGAImageView sVGAImageView, final C11175f fVar, C11180g gVar) {
        if (!TextUtils.isEmpty(str) && sVGAImageView != null && gVar != null) {
            gVar.m34353a(str, new C11180g.AbstractC11184c() { // from class: com.tomatolive.library.utils.SvgaUtils.4
                @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
                public void onError() {
                }

                @Override // com.opensource.svgaplayer.C11180g.AbstractC11184c
                public void onComplete(C11190i iVar) {
                    SVGAImageView.this.setVisibility(0);
                    SVGAImageView.this.setVideoItem(iVar, fVar);
                    SVGAImageView.this.m34533b();
                }
            });
        }
    }
}
