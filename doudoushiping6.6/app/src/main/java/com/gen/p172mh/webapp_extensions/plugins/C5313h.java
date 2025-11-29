package com.gen.p172mh.webapp_extensions.plugins;

import android.net.Uri;
import android.support.annotation.AbstractC0208af;
import android.util.Log;
import com.gen.p172mh.webapp_extensions.matisse.Matisse;
import com.gen.p172mh.webapp_extensions.matisse.MimeType;
import com.gen.p172mh.webapp_extensions.matisse.internal.utils.MediaStoreCompat;
import com.gen.p172mh.webapp_extensions.matisse.listener.OnCheckedListener;
import com.gen.p172mh.webapp_extensions.matisse.listener.OnSelectedListener;
import com.gen.p172mh.webapp_extensions.rxpermission.RxPermissions;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.utils.FileUtils;
import com.gen.p172mh.webapps.utils.Logger;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.umeng.socialize.net.dplus.C16398a;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.plugins.h */
/* loaded from: classes4.dex */
public class C5313h extends Plugin {

    /* renamed from: b */
    public static final String[] f15696b = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"};

    /* renamed from: a */
    Plugin.AbstractC5681b f15697a;

    /* renamed from: c */
    MediaStoreCompat f15698c;

    public C5313h() {
        super("pick.image");
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        Logger.m51440i("input", "input:" + str);
        Map map = (Map) new Gson().fromJson(str, new TypeToken<HashMap<String, Integer>>() { // from class: com.gen.mh.webapp_extensions.plugins.h.1
        }.getType());
        if (map != null) {
            this.f15697a = bVar;
            int intValue = ((Integer) map.get("sourceType")).intValue();
            int i = 1;
            if (intValue == 1) {
                if (map.get("count") != null) {
                    i = ((Integer) map.get("count")).intValue();
                }
                m52169a(i, false);
            } else if (intValue == 2) {
                m52170a();
            } else if (intValue != 3) {
                bVar.response(null);
            } else {
                m52169a(map.get("count") == null ? 1 : ((Integer) map.get("count")).intValue(), true);
            }
        } else {
            bVar.response(null);
        }
    }

    /* renamed from: a */
    private void m52169a(final int i, final boolean z) {
        getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.plugins.h.2
            @Override // java.lang.Runnable
            public void run() {
                new RxPermissions(C5313h.this.getWebViewFragment().getActivity()).request(C5313h.f15696b).subscribe(new AbstractC17742ag<Boolean>() { // from class: com.gen.mh.webapp_extensions.plugins.h.2.1
                    @Override // io.reactivex.AbstractC17742ag
                    public void onComplete() {
                    }

                    @Override // io.reactivex.AbstractC17742ag
                    public void onError(Throwable th) {
                    }

                    @Override // io.reactivex.AbstractC17742ag
                    public void onSubscribe(AbstractC17789b bVar) {
                    }

                    /* renamed from: a */
                    public void onNext(Boolean bool) {
                        if (bool.booleanValue()) {
                            Matisse.from(C5313h.this.getWebViewFragment().getFragment()).choose(MimeType.ofImage(), false).countable(true).capture(z).spanCount(4).maxSelectable(i).restrictOrientation(1).thumbnailScale(0.85f).setOnSelectedListener(new OnSelectedListener() { // from class: com.gen.mh.webapp_extensions.plugins.h.2.1.2
                                @Override // com.gen.p172mh.webapp_extensions.matisse.listener.OnSelectedListener
                                public void onSelected(@AbstractC0208af List<Uri> list, @AbstractC0208af List<String> list2) {
                                    Log.e("onSelected", "onSelected: pathList=" + list2);
                                }
                            }).originalEnable(false).showSingleMediaType(true).maxOriginalSize(10).autoHideToolbarOnSingleTap(true).setOnCheckedListener(new OnCheckedListener() { // from class: com.gen.mh.webapp_extensions.plugins.h.2.1.1
                                @Override // com.gen.p172mh.webapp_extensions.matisse.listener.OnCheckedListener
                                public void onCheck(boolean z2) {
                                    Log.e("isChecked", "onCheck: isChecked=" + z2);
                                }
                            }).forResult(13158, C5313h.this.getWebViewFragment().getTempDir().getAbsolutePath());
                            return;
                        }
                        Logger.m51441i("permission is not allowed");
                        HashMap hashMap = new HashMap();
                        hashMap.put(C16398a.f51290X, false);
                        hashMap.put("msg", "permission is not allowed");
                        C5313h.this.f15697a.response(hashMap);
                    }
                });
            }
        });
    }

    /* renamed from: a */
    private void m52170a() {
        this.f15698c = new MediaStoreCompat(getWebViewFragment().getActivity(), getWebViewFragment().getFragment(), getWebViewFragment().getTempDir().getAbsolutePath());
        this.f15698c.dispatchCaptureIntent(getWebViewFragment().getContext(), 13158);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.gen.mh.webapp_extensions.plugins.h$3] */
    /* renamed from: a */
    public void m52167a(final List<String> list) {
        if (list == null) {
            String currentPhotoPath = this.f15698c.getCurrentPhotoPath();
            ArrayList arrayList = new ArrayList();
            arrayList.add(currentPhotoPath);
            list = arrayList;
        }
        new Thread() { // from class: com.gen.mh.webapp_extensions.plugins.h.3
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                super.run();
                List list2 = list;
                if (list2 == null || list2.size() == 0) {
                    C5313h.this.f15697a.response(null);
                    return;
                }
                HashMap hashMap = new HashMap();
                hashMap.put(C16398a.f51290X, true);
                HashMap hashMap2 = new HashMap();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (String str : list) {
                    File file = new File(str);
                    if (file.exists()) {
                        String absolutePath = C5313h.this.getWebViewFragment().getTempDir().getAbsolutePath();
                        HashMap hashMap3 = new HashMap();
                        if (str.startsWith(absolutePath)) {
                            String str2 = "tmp://" + str.replace(absolutePath, "");
                            hashMap3.put("path", str2);
                            arrayList3.add(str2);
                        } else {
                            FileUtils.copyFile(str, absolutePath + File.separator + file.getName());
                            StringBuilder sb = new StringBuilder();
                            sb.append("tmp:///");
                            sb.append(file.getName());
                            String sb2 = sb.toString();
                            hashMap3.put("path", sb2);
                            arrayList3.add(sb2);
                        }
                        hashMap3.put("size", Long.valueOf(file.length()));
                        arrayList2.add(hashMap3);
                    }
                }
                hashMap2.put("tempFilePaths", arrayList3);
                if (arrayList2.size() > 0) {
                    hashMap2.put("tempFiles", arrayList2);
                }
                hashMap.put("data", hashMap2);
                C5313h.this.f15697a.response(hashMap);
            }
        }.start();
    }
}
