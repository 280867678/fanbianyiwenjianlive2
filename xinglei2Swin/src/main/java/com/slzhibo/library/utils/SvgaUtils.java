package com.slzhibo.library.utils;

import android.text.TextUtils;
import com.slzhibo.library.download.ResHotLoadManager;
import com.slzhibo.library.ui.view.widget.svga.SVGACallback;
import com.slzhibo.library.ui.view.widget.svga.SVGADrawable;
import com.slzhibo.library.ui.view.widget.svga.SVGADynamicEntity;
import com.slzhibo.library.ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser$ParseCompletion;
import com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.InputStream;

public class SvgaUtils {
    public static void playHotLoadRes(final String str, final SVGAImageView sVGAImageView, final SVGAParser sVGAParser) {
        if (!(TextUtils.isEmpty(str) || sVGAImageView == null)) {
            if (sVGAParser != null) {
                if (FileUtils.isExist(str)) {
                    try {
                        Observable.just(Boolean.valueOf(true)).map(new -$$Lambda$SvgaUtils$7z83g-BqbywDIVTz44VRumDp2mo(str)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<InputStream>() {
                            public void accept(InputStream inputStream) {
                                if (inputStream != null) {
                                    sVGAParser.decodeFromInputStream(inputStream, str, new SVGAParser$ParseCompletion() {
                                        public void onError() {
                                        }

                                        public void onComplete(SVGAVideoEntity sVGAVideoEntity) {
                                            sVGAImageView.setVisibility(0);
                                            sVGAImageView.setVideoItem(sVGAVideoEntity);
                                            sVGAImageView.startAnimation();
                                        }
                                    }, true);
                                }
                            }
                        });
                    } catch (String str2) {
                        str2.printStackTrace();
                    }
                } else {
                    ResHotLoadManager.getInstance().reLoad();
                }
            }
        }
    }

    public static void playHotLoadRes(final String str, final SVGAImageView sVGAImageView, final SVGAParser sVGAParser, final SVGACallback sVGACallback) {
        if (TextUtils.isEmpty(str)) {
            if (sVGACallback != null) {
                sVGACallback.onFinished();
            }
            return;
        }
        if (sVGAImageView != null) {
            if (sVGAParser != null) {
                if (FileUtils.isExist(str)) {
                    try {
                        Observable.just(Boolean.valueOf(true)).map(new -$$Lambda$SvgaUtils$9aimsslqkcf8EMumTdqBiIekCBc(str)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<InputStream>() {
                            public void accept(InputStream inputStream) {
                                if (inputStream != null) {
                                    sVGAParser.decodeFromInputStream(inputStream, str, new SVGAParser$ParseCompletion() {
                                        public void onError() {
                                            SVGACallback sVGACallback = sVGACallback;
                                            if (sVGACallback != null) {
                                                sVGACallback.onFinished();
                                            }
                                        }

                                        public void onComplete(SVGAVideoEntity sVGAVideoEntity) {
                                            sVGAImageView.setVisibility(0);
                                            sVGAImageView.setVideoItem(sVGAVideoEntity);
                                            sVGAImageView.startAnimation();
                                        }
                                    }, true);
                                }
                            }

                            public void onError(Throwable th) {
                                super.onError(th);
                                th = sVGACallback;
                                if (th != null) {
                                    th.onFinished();
                                }
                            }
                        });
                    } catch (String str2) {
                        str2.printStackTrace();
                    }
                } else {
                    if (sVGACallback != null) {
                        sVGACallback.onFinished();
                    }
                    ResHotLoadManager.getInstance().reLoad();
                }
            }
        }
    }

    public static void playAssetRes(String str, final SVGAImageView sVGAImageView, SVGAParser sVGAParser) {
        if (!(TextUtils.isEmpty(str) || sVGAImageView == null)) {
            if (sVGAParser != null) {
                sVGAParser.decodeFromAssets(str, new SVGAParser$ParseCompletion() {
                    public void onError() {
                    }

                    public void onComplete(SVGAVideoEntity sVGAVideoEntity) {
                        sVGAImageView.setVisibility(0);
                        sVGAImageView.setImageDrawable(new SVGADrawable(sVGAVideoEntity));
                        sVGAImageView.startAnimation();
                    }
                });
            }
        }
    }

    public static void playAssetRes(String str, final SVGAImageView sVGAImageView, final SVGADynamicEntity sVGADynamicEntity, SVGAParser sVGAParser) {
        if (!(TextUtils.isEmpty(str) || sVGAImageView == null)) {
            if (sVGAParser != null) {
                sVGAParser.decodeFromAssets(str, new SVGAParser$ParseCompletion() {
                    public void onError() {
                    }

                    public void onComplete(SVGAVideoEntity sVGAVideoEntity) {
                        sVGAImageView.setVisibility(0);
                        sVGAImageView.setVideoItem(sVGAVideoEntity, sVGADynamicEntity);
                        sVGAImageView.startAnimation();
                    }
                });
            }
        }
    }
}
