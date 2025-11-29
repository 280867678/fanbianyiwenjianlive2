package com.toad.jccustomer.view;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.app.ActivityCompat;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.Toolbar;
import android.view.View;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.TextView;
import co.tinode.tinodesdk.C1908R;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.PathUtils;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.MyGridView;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.bean.ProblemTypesBean;
import com.toad.jccustomer.presenter.FeedbackPresenterImpl;
import com.toad.jccustomer.view.FeedbackActivity;
import com.toad.jccustomer.view.FeedbackImageAdapter;
import com.toad.jccustomer.widgets.BottomDialog;
import com.toad.jccustomer.widgets.BottomListDialog;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p477jc.customer.p480b.C18823f;
import p477jc.customer.p481c.AbstractC18836g;
import p477jc.customer.p482d.AbstractC18846d;
import p477jc.photopicker.activity.BGAPhotoPickerActivity;
import p477jc.photopicker.activity.BGAPhotoPreviewActivity;
import p477jc.photopicker.util.BGAPhotoHelper;
import p477jc.photopicker.util.BGAPhotoPickerUtil;

/* loaded from: classes5.dex */
public class FeedbackActivity extends JCCoreBasicActivity implements FeedbackImageAdapter.OnGridInterface, BottomListDialog.OnConfirmInterface, AbstractC18846d {

    /* renamed from: a */
    public int f48752a = 5;

    /* renamed from: b */
    public BGAPhotoHelper f48753b;

    /* renamed from: c */
    public EditText f48754c;

    /* renamed from: d */
    public EditText f48755d;

    /* renamed from: e */
    public Toolbar f48756e;

    /* renamed from: f */
    public MyGridView f48757f;

    /* renamed from: g */
    public FeedbackImageAdapter f48758g;

    /* renamed from: h */
    public TextView f48759h;

    /* renamed from: i */
    public TextView f48760i;

    /* renamed from: j */
    public BottomListDialog f48761j;

    /* renamed from: k */
    public AbstractC18836g f48762k;

    /* renamed from: l */
    public ProblemTypesBean f48763l;

    /* renamed from: m */
    public ArrayList<String> f48764m;

    /* renamed from: n */
    public BottomDialog f48765n;

    /* renamed from: com.toad.jccustomer.view.FeedbackActivity$3 */
    /* loaded from: classes5.dex */
    public class RunnableC141863 implements Runnable {
        public RunnableC141863() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FeedbackActivity feedbackActivity = FeedbackActivity.this;
            BottomListDialog bottomListDialog = feedbackActivity.f48761j;
            FeedbackPresenterImpl feedbackPresenterImpl = (FeedbackPresenterImpl) feedbackActivity.f48762k;
            if (feedbackPresenterImpl.f48660d == null) {
                feedbackPresenterImpl.f48660d = new ArrayList();
            }
            bottomListDialog.setDataList(feedbackPresenterImpl.f48660d);
            FeedbackActivity.this.f48761j.showDialog();
        }
    }

    /* renamed from: a */
    public void m25320a(int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            requestPermissions(new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"}, i);
            return;
        }
        BGAPhotoHelper bGAPhotoHelper = new BGAPhotoHelper(PathUtils.getPathFile());
        this.f48753b = bGAPhotoHelper;
        try {
            startActivityForResult(bGAPhotoHelper.getTakePhotoIntent(), i);
        } catch (Exception unused) {
            BGAPhotoPickerUtil.show(C1908R.string.jccore_bga_pp_not_support_take_photo);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 101) {
                ArrayList<String> selectedPhotos = BGAPhotoPickerActivity.getSelectedPhotos(intent);
                this.f48764m = selectedPhotos;
                FeedbackImageAdapter feedbackImageAdapter = this.f48758g;
                if (feedbackImageAdapter == null) {
                    throw null;
                } else if (selectedPhotos != null) {
                    feedbackImageAdapter.f48778a = selectedPhotos;
                    feedbackImageAdapter.notifyDataSetChanged();
                }
            } else if (i == 103) {
                ArrayList arrayList = new ArrayList(Arrays.asList(this.f48753b.getCameraFilePath()));
                if (arrayList.size() >= 1) {
                    if (this.f48764m == null) {
                        this.f48764m = new ArrayList<>();
                    }
                    this.f48764m.add(arrayList.get(0));
                    FeedbackImageAdapter feedbackImageAdapter2 = this.f48758g;
                    ArrayList<String> arrayList2 = this.f48764m;
                    if (feedbackImageAdapter2 == null) {
                        throw null;
                    } else if (arrayList2 != null) {
                        feedbackImageAdapter2.f48778a = arrayList2;
                        feedbackImageAdapter2.notifyDataSetChanged();
                    }
                } else {
                    return;
                }
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.toad.jccustomer.view.FeedbackImageAdapter.OnGridInterface
    public void onAddClick() {
        BottomDialog bottomDialog = new BottomDialog(this, 0, new BottomDialog.OnBottonItemClickListener() { // from class: com.toad.jccustomer.view.FeedbackActivity.4
            @Override // com.toad.jccustomer.widgets.BottomDialog.OnBottonItemClickListener
            public void itemclick(BottomDialog.ITEM item, int i, Map<String, Object> map) {
                if (BottomDialog.ITEM.ITEM1 == item) {
                    FeedbackActivity feedbackActivity = FeedbackActivity.this;
                    if (feedbackActivity == null) {
                        throw null;
                    } else if (ContextCompat.checkSelfPermission(feedbackActivity, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        ActivityCompat.requestPermissions(feedbackActivity, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 101);
                    } else {
                        feedbackActivity.startActivityForResult(new BGAPhotoPickerActivity.IntentBuilder(feedbackActivity).maxChooseCount(feedbackActivity.f48752a).selectedPhotos(feedbackActivity.f48764m).pauseOnScroll(false).build(), 101);
                    }
                } else if (BottomDialog.ITEM.ITEM2 == item) {
                    FeedbackActivity.this.m25320a(103);
                }
            }
        }, null);
        this.f48765n = bottomDialog;
        bottomDialog.showDialog();
    }

    @Override // com.toad.jccustomer.widgets.BottomListDialog.OnConfirmInterface
    public void onConfirm(ProblemTypesBean problemTypesBean) {
        this.f48763l = problemTypesBean;
        if (problemTypesBean != null) {
            TextView textView = this.f48759h;
            textView.setText("" + this.f48763l.getName());
        }
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C14030R.C14034layout.jccustomer_activity_feedback);
        Toolbar toolbar = (Toolbar) findViewById(C14030R.C14033id.toolbar);
        this.f48756e = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        this.f48756e.setTitle("反馈问题");
        this.f48761j = new BottomListDialog(this, this);
        this.f48759h = (TextView) findViewById(C14030R.C14033id.tv_problemtype);
        this.f48760i = (TextView) findViewById(C14030R.C14033id.tv_submitData);
        this.f48754c = (EditText) findViewById(C14030R.C14033id.et_title);
        this.f48755d = (EditText) findViewById(C14030R.C14033id.et_desc);
        this.f48760i.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.FeedbackActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String str;
                FeedbackActivity feedbackActivity = FeedbackActivity.this;
                if (feedbackActivity.f48763l == null) {
                    str = "请选择问题类型";
                } else {
                    final String trim = feedbackActivity.f48754c.getText().toString().trim();
                    if (JCCoreHttpInterface.isNull(trim)) {
                        str = "请输入问题标题";
                    } else {
                        final String trim2 = feedbackActivity.f48755d.getText().toString().trim();
                        if (JCCoreHttpInterface.isNull(trim2)) {
                            str = "请输入问题描述";
                        } else {
                            ArrayList<String> arrayList = feedbackActivity.f48764m;
                            if (arrayList == null || arrayList.size() < 1) {
                                ((FeedbackPresenterImpl) feedbackActivity.f48762k).m25363a(feedbackActivity.f48763l, trim, trim2, "");
                                return;
                            }
                            AbstractC18836g gVar = feedbackActivity.f48762k;
                            final ProblemTypesBean problemTypesBean = feedbackActivity.f48763l;
                            ArrayList<String> arrayList2 = feedbackActivity.f48764m;
                            final FeedbackPresenterImpl feedbackPresenterImpl = (FeedbackPresenterImpl) gVar;
                            ((FeedbackActivity) feedbackPresenterImpl.f48657a).showWaitDialog();
                            ((C18823f) feedbackPresenterImpl.f48659c).multiUpload(arrayList2, new RequestCallback() { // from class: com.toad.jccustomer.presenter.FeedbackPresenterImpl.3
                                @Override // co.tinode.tinodesdk.http.RequestCallback
                                public void onFailure(int i, String str2, ResponseBean responseBean) {
                                    ((FeedbackActivity) FeedbackPresenterImpl.this.f48657a).hideWwatDialog();
                                    JCCoreApplication.showJcToast("" + str2);
                                }

                                @Override // co.tinode.tinodesdk.http.RequestCallback
                                public void onSuccess(ResponseBean responseBean) {
                                    List list = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<String>>() { // from class: com.toad.jccustomer.presenter.FeedbackPresenterImpl.3.1
                                    }.getType());
                                    StringBuffer stringBuffer = new StringBuffer();
                                    if (list != null) {
                                        for (int i = 0; i < list.size(); i++) {
                                            stringBuffer.append((String) list.get(i));
                                            if (i < list.size() - 1) {
                                                stringBuffer.append(C16737c.f52602r);
                                            }
                                        }
                                    }
                                    FeedbackPresenterImpl.this.m25363a(problemTypesBean, trim, trim2, stringBuffer.toString());
                                }
                            });
                            return;
                        }
                    }
                }
                JCCoreApplication.showJcToast(str);
            }
        });
        this.f48759h.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.FeedbackActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FeedbackPresenterImpl feedbackPresenterImpl = (FeedbackPresenterImpl) FeedbackActivity.this.f48762k;
                if (feedbackPresenterImpl.f48660d == null) {
                    feedbackPresenterImpl.f48660d = new ArrayList();
                }
                if (feedbackPresenterImpl.f48660d.size() < 1) {
                    ((FeedbackPresenterImpl) FeedbackActivity.this.f48762k).m25364a(1);
                    return;
                }
                FeedbackActivity feedbackActivity = FeedbackActivity.this;
                if (feedbackActivity != null) {
                    feedbackActivity.runOnUiThread(new RunnableC141863());
                    return;
                }
                throw null;
            }
        });
        this.f48757f = (MyGridView) findViewById(C14030R.C14033id.gridView);
        FeedbackImageAdapter feedbackImageAdapter = new FeedbackImageAdapter(this, this);
        this.f48758g = feedbackImageAdapter;
        this.f48757f.setAdapter((ListAdapter) feedbackImageAdapter);
        FeedbackPresenterImpl feedbackPresenterImpl = new FeedbackPresenterImpl(this);
        this.f48762k = feedbackPresenterImpl;
        feedbackPresenterImpl.m25364a(0);
    }

    @Override // com.toad.jccustomer.view.FeedbackImageAdapter.OnGridInterface
    public void onItemClick(int i) {
        ArrayList<String> arrayList = this.f48764m;
        if (arrayList != null && arrayList.size() >= 1) {
            ArrayList<Object> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.f48764m);
            Collections.reverse(arrayList2);
            startActivity(new BGAPhotoPreviewActivity.IntentBuilder(this).previewPhotosMulti(arrayList2).currentPosition((i < 0 || i >= arrayList2.size()) ? arrayList2.size() - 1 : (arrayList2.size() - 1) - i).build());
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity, android.support.p019v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, @AbstractC0208af String[] strArr, @AbstractC0208af int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 103) {
            if (iArr.length > 0 && iArr[0] == 0) {
                BGAPhotoHelper bGAPhotoHelper = new BGAPhotoHelper(PathUtils.getPathFile());
                this.f48753b = bGAPhotoHelper;
                try {
                    startActivityForResult(bGAPhotoHelper.getTakePhotoIntent(), i);
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    BGAPhotoPickerUtil.show(C1908R.string.jccore_bga_pp_not_support_take_photo);
                    return;
                }
            }
        } else if (i != 101) {
            return;
        } else {
            if (iArr.length > 0 && iArr[0] == 0) {
                startActivityForResult(new BGAPhotoPickerActivity.IntentBuilder(this).maxChooseCount(this.f48752a).selectedPhotos(this.f48764m).pauseOnScroll(false).build(), i);
                return;
            }
        }
        JCCoreApplication.showJcToast("权限被拒绝");
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
