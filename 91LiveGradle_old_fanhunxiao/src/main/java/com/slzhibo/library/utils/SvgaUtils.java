package com.slzhibo.library.utils;

import android.text.TextUtils;
import com.slzhibo.library.download.ResHotLoadManager;
import com.slzhibo.library.p095ui.view.widget.svga.SVGACallback;
import com.slzhibo.library.p095ui.view.widget.svga.SVGADrawable;
import com.slzhibo.library.p095ui.view.widget.svga.SVGADynamicEntity;
import com.slzhibo.library.p095ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.p095ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.p095ui.view.widget.svga.SVGAVideoEntity;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.io.InputStream;
import p114io.reactivex.Observable;
import p114io.reactivex.android.schedulers.AndroidSchedulers;
import p114io.reactivex.functions.Function;
import p114io.reactivex.schedulers.Schedulers;

public class SvgaUtils {
    public static void playHotLoadRes(final String str, final SVGAImageView sVGAImageView, final SVGAParser sVGAParser) {
        if (!TextUtils.isEmpty(str) && sVGAImageView != null && sVGAParser != null) {
            if (!FileUtils.isExist(str)) {
                ResHotLoadManager.getInstance().reLoad();
                return;
            }
            try {
                Observable.just(true).map(new Function(str) {
                    /* class com.slzhibo.library.utils.$$Lambda$SvgaUtils$7z83gBqbywDIVTz44VRumDp2mo */
                    private final /* synthetic */ String f$0;

                    {
                        this.f$0 = r1;
                    }

                    @Override // p114io.reactivex.functions.Function
                    public final Object apply(Object obj) {
                        Boolean bool = (Boolean) obj;
                        return FileUtils.getSVGAFileInputStream(this.f$0);
                    }
                }).subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<InputStream>() {
                    /* class com.slzhibo.library.utils.SvgaUtils.C43431 */

                    public void accept(InputStream inputStream) {
                        if (inputStream != null) {
                            sVGAParser.decodeFromInputStream(inputStream, str, new SVGAParser.ParseCompletion() {
                                /* class com.slzhibo.library.utils.SvgaUtils.C43431.C43441 */

                                @Override // com.slzhibo.library.p095ui.view.widget.svga.SVGAParser.ParseCompletion
                                public void onError() {
                                }

                                @Override // com.slzhibo.library.p095ui.view.widget.svga.SVGAParser.ParseCompletion
                                public void onComplete(SVGAVideoEntity sVGAVideoEntity) {
                                    sVGAImageView.setVisibility(0);
                                    sVGAImageView.setVideoItem(sVGAVideoEntity);
                                    sVGAImageView.startAnimation();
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

    public static void playHotLoadRes(final String str, final SVGAImageView sVGAImageView, final SVGAParser sVGAParser, final SVGACallback sVGACallback) {
        if (TextUtils.isEmpty(str)) {
            if (sVGACallback != null) {
                sVGACallback.onFinished();
            }
        } else if (sVGAImageView != null && sVGAParser != null) {
            if (!FileUtils.isExist(str)) {
                if (sVGACallback != null) {
                    sVGACallback.onFinished();
                }
                ResHotLoadManager.getInstance().reLoad();
                return;
            }
            try {
                Observable.just(true).map(new Function(str) {
                    /* class com.slzhibo.library.utils.$$Lambda$SvgaUtils$9aimsslqkcf8EMumTdqBiIekCBc */
                    private final /* synthetic */ String f$0;

                    {
                        this.f$0 = r1;
                    }

                    @Override // p114io.reactivex.functions.Function
                    public final Object apply(Object obj) {
                        Boolean bool = (Boolean) obj;
                        return FileUtils.getSVGAFileInputStream(this.f$0);
                    }
                }).subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<InputStream>() {
                    /* class com.slzhibo.library.utils.SvgaUtils.C43452 */

                    public void accept(InputStream inputStream) {
                        if (inputStream != null) {
                            sVGAParser.decodeFromInputStream(inputStream, str, new SVGAParser.ParseCompletion() {
                                /* class com.slzhibo.library.utils.SvgaUtils.C43452.C43461 */

                                @Override // com.slzhibo.library.p095ui.view.widget.svga.SVGAParser.ParseCompletion
                                public void onError() {
                                    SVGACallback sVGACallback = sVGACallback;
                                    if (sVGACallback != null) {
                                        sVGACallback.onFinished();
                                    }
                                }

                                @Override // com.slzhibo.library.p095ui.view.widget.svga.SVGAParser.ParseCompletion
                                public void onComplete(SVGAVideoEntity sVGAVideoEntity) {
                                    sVGAImageView.setVisibility(0);
                                    sVGAImageView.setVideoItem(sVGAVideoEntity);
                                    sVGAImageView.startAnimation();
                                }
                            }, true);
                        }
                    }

                    @Override // p114io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                    public void onError(Throwable th) {
                        super.onError(th);
                        SVGACallback sVGACallback = sVGACallback;
                        if (sVGACallback != null) {
                            sVGACallback.onFinished();
                        }
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void playAssetRes(String str, final SVGAImageView sVGAImageView, SVGAParser sVGAParser) {
        if (!TextUtils.isEmpty(str) && sVGAImageView != null && sVGAParser != null) {
            sVGAParser.decodeFromAssets(str, new SVGAParser.ParseCompletion() {
                /* class com.slzhibo.library.utils.SvgaUtils.C43473 */

                @Override // com.slzhibo.library.p095ui.view.widget.svga.SVGAParser.ParseCompletion
                public void onError() {
                }

                @Override // com.slzhibo.library.p095ui.view.widget.svga.SVGAParser.ParseCompletion
                public void onComplete(SVGAVideoEntity sVGAVideoEntity) {
                    sVGAImageView.setVisibility(0);
                    sVGAImageView.setImageDrawable(new SVGADrawable(sVGAVideoEntity));
                    sVGAImageView.startAnimation();
                }
            });
        }
    }

    public static void playAssetRes(String str, final SVGAImageView sVGAImageView, final SVGADynamicEntity sVGADynamicEntity, SVGAParser sVGAParser) {
        if (!TextUtils.isEmpty(str) && sVGAImageView != null && sVGAParser != null) {
            sVGAParser.decodeFromAssets(str, new SVGAParser.ParseCompletion() {
                /* class com.slzhibo.library.utils.SvgaUtils.C43484 */

                @Override // com.slzhibo.library.p095ui.view.widget.svga.SVGAParser.ParseCompletion
                public void onError() {
                }

                @Override // com.slzhibo.library.p095ui.view.widget.svga.SVGAParser.ParseCompletion
                public void onComplete(SVGAVideoEntity sVGAVideoEntity) {
                    sVGAImageView.setVisibility(0);
                    sVGAImageView.setVideoItem(sVGAVideoEntity, sVGADynamicEntity);
                    sVGAImageView.startAnimation();
                }
            });
        }
    }
}
