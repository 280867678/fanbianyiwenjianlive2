package com.toad.jcchat.view;

import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.ActivityCompat;
import android.support.p019v4.app.FragmentActivity;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.Toolbar;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.C1908R;
import co.tinode.tinodesdk.DateFormatUtils;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.PathUtils;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import com.one.cucumber.p290i.C9025c;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.p398b.AbstractC13508af;
import com.toad.jcchat.p398b.C13565l;
import com.toad.jcchat.widgets.BottomDialog;
import com.toad.jcchat.widgets.DialogC13985b;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import p477jc.contrarywind.view.WheelView;
import p477jc.glide.Glide;
import p477jc.glide.RequestBuilder;
import p477jc.glide.RequestManager;
import p477jc.glide.request.RequestOptions;
import p477jc.photopicker.activity.BGAPhotoPickerActivity;
import p477jc.photopicker.util.BGAPhotoHelper;
import p477jc.photopicker.util.BGAPhotoPickerUtil;
import p477jc.pickerview.builder.TimePickerBuilder;
import p477jc.pickerview.listener.OnTimeSelectListener;

/* loaded from: classes5.dex */
public class PersonSetActivity extends JCCoreBasicActivity implements AbstractC13958m {

    /* renamed from: a */
    Toolbar f48131a;

    /* renamed from: b */
    ImageView f48132b;

    /* renamed from: c */
    TextView f48133c;

    /* renamed from: d */
    TextView f48134d;

    /* renamed from: e */
    TextView f48135e;

    /* renamed from: f */
    TextView f48136f;

    /* renamed from: g */
    BottomDialog f48137g;

    /* renamed from: h */
    RelativeLayout f48138h;

    /* renamed from: i */
    AbstractC13508af f48139i;

    /* renamed from: k */
    LinearLayout f48141k;

    /* renamed from: l */
    RelativeLayout f48142l;

    /* renamed from: m */
    ImageButton f48143m;

    /* renamed from: o */
    ClipboardManager f48145o;

    /* renamed from: p */
    FrameLayout f48146p;

    /* renamed from: q */
    FrameLayout f48147q;

    /* renamed from: r */
    DialogC13985b f48148r;

    /* renamed from: t */
    private BGAPhotoHelper f48150t;

    /* renamed from: u */
    private InputMethodManager f48151u;

    /* renamed from: s */
    private int f48149s = 1;

    /* renamed from: j */
    HashMap<String, Object> f48140j = new HashMap<>();

    /* renamed from: n */
    File f48144n = null;

    @Override // com.toad.jcchat.view.AbstractC13958m
    /* renamed from: a */
    public void mo25569a() {
        showWaitDialog();
    }

    /* renamed from: a */
    public void m25641a(int i) {
        if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, i);
        } else {
            startActivityForResult(new BGAPhotoPickerActivity.IntentBuilder(this).maxChooseCount(this.f48149s).selectedPhotos(null).pauseOnScroll(false).build(), i);
        }
    }

    /* renamed from: a */
    public void m25640a(int i, Map<String, Object> map) {
        BottomDialog bottomDialog = new BottomDialog(this, i, new BottomDialog.AbstractC13966a() { // from class: com.toad.jcchat.view.PersonSetActivity.7
            @Override // com.toad.jcchat.widgets.BottomDialog.AbstractC13966a
            /* renamed from: a */
            public void mo25548a(BottomDialog.ITEM item, int i2, Map<String, Object> map2) {
                if (i2 != 1) {
                    return;
                }
                if (BottomDialog.ITEM.ITEM1 == item) {
                    PersonSetActivity.this.m25641a(101);
                } else if (BottomDialog.ITEM.ITEM2 == item) {
                    PersonSetActivity.this.m25639b(103);
                }
            }
        }, map);
        this.f48137g = bottomDialog;
        bottomDialog.m25550a();
    }

    @Override // com.toad.jcchat.view.AbstractC13958m
    /* renamed from: b */
    public void mo25568b() {
        hideWwatDialog();
    }

    /* renamed from: b */
    public void m25639b(int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            requestPermissions(new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"}, i);
            return;
        }
        BGAPhotoHelper bGAPhotoHelper = new BGAPhotoHelper(PathUtils.getPathFile());
        this.f48150t = bGAPhotoHelper;
        try {
            startActivityForResult(bGAPhotoHelper.getTakePhotoIntent(), i);
        } catch (Exception unused) {
            BGAPhotoPickerUtil.show(C1908R.string.jccore_bga_pp_not_support_take_photo);
        }
    }

    @Override // com.toad.jcchat.view.AbstractC13958m
    /* renamed from: c */
    public void mo25567c() {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.PersonSetActivity.8
            @Override // java.lang.Runnable
            public void run() {
                PersonSetActivity.this.f48140j.clear();
                PersonSetActivity.this.m25636f();
            }
        });
    }

    /* renamed from: d */
    public void m25638d() {
        RequestOptions requestOptions;
        RequestBuilder<Drawable> requestBuilder;
        if (this.f48144n != null) {
            requestBuilder = Glide.with((FragmentActivity) this).load(this.f48144n);
            requestOptions = new RequestOptions();
        } else {
            RequestManager with = Glide.with((FragmentActivity) this);
            requestBuilder = with.load("" + JCCoreInterface.getInstance().getJcCoreUserData().getLogo());
            requestOptions = new RequestOptions();
        }
        requestBuilder.apply(requestOptions.circleCrop().placeholder(C13465R.C13467drawable.jcchat_bg_pictureloading_big).error(C13465R.C13467drawable.jcchat_photo_right_circle)).into(this.f48132b);
    }

    /* renamed from: e */
    public void m25637e() {
        View currentFocus = getCurrentFocus();
        if (currentFocus != null) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
        }
    }

    /* renamed from: f */
    public void m25636f() {
        TextView textView;
        String str;
        int sex = JCCoreInterface.getInstance().getJcCoreUserData().getSex();
        if (sex == 1) {
            textView = this.f48135e;
            str = "男";
        } else if (sex == 2) {
            textView = this.f48135e;
            str = "女";
        } else if (sex == 3) {
            textView = this.f48135e;
            str = "保密";
        } else {
            textView = this.f48135e;
            str = "未设置";
        }
        textView.setText(str);
        this.f48134d.setText(JCCoreHttpInterface.isNull(JCCoreInterface.getInstance().getJcCoreUserData().getBirthday()) ? "未选择" : JCCoreInterface.getInstance().getJcCoreUserData().getBirthday());
    }

    @Override // android.app.Activity
    public void finish() {
        View currentFocus = getCurrentFocus();
        InputMethodManager inputMethodManager = this.f48151u;
        if (!(inputMethodManager == null || currentFocus == null)) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
        if (this.f48139i.mo25967a()) {
            setResult(-1);
        }
        super.finish();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i != 3) {
                try {
                    if (i == 101) {
                        ArrayList<String> selectedPhotos = BGAPhotoPickerActivity.getSelectedPhotos(intent);
                        if (selectedPhotos.size() >= 1) {
                            BGAPhotoHelper bGAPhotoHelper = new BGAPhotoHelper(PathUtils.getPathFile());
                            this.f48150t = bGAPhotoHelper;
                            startActivityForResult(bGAPhotoHelper.getCropIntent(selectedPhotos.get(0), 200, 200), 3);
                        } else {
                            return;
                        }
                    } else if (i == 103) {
                        ArrayList arrayList = new ArrayList(Arrays.asList(this.f48150t.getCameraFilePath()));
                        if (arrayList.size() >= 1) {
                            startActivityForResult(this.f48150t.getCropIntent((String) arrayList.get(0), 200, 200), 3);
                        } else {
                            return;
                        }
                    }
                } catch (Exception e) {
                    this.f48150t.deleteCropFile();
                    BGAPhotoPickerUtil.show("不支持裁剪");
                    e.printStackTrace();
                }
            } else {
                this.f48144n = new File(this.f48150t.getCropFilePath());
                m25638d();
                this.f48139i.mo25965a(this.f48144n.getPath(), this.f48140j);
            }
        } else if (i == 3) {
            this.f48150t.deleteCameraFile();
            this.f48150t.deleteCropFile();
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setContentView(C13465R.C13469layout.jcchat_activity_personset);
        Toolbar toolbar = (Toolbar) findViewById(C13465R.C13468id.toolbar);
        this.f48131a = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle(C9025c.C9102z.C9110h.f30118a);
        this.f48151u = (InputMethodManager) getSystemService("input_method");
        this.f48145o = (ClipboardManager) getSystemService("clipboard");
        this.f48132b = (ImageView) findViewById(C13465R.C13468id.iv_logo);
        this.f48143m = (ImageButton) findViewById(C13465R.C13468id.ib_copy);
        this.f48136f = (TextView) findViewById(C13465R.C13468id.tv_nickname);
        this.f48133c = (TextView) findViewById(C13465R.C13468id.tv_name);
        this.f48138h = (RelativeLayout) findViewById(C13465R.C13468id.layout_logo);
        this.f48141k = (LinearLayout) findViewById(C13465R.C13468id.layout_root);
        this.f48142l = (RelativeLayout) findViewById(C13465R.C13468id.layout_borthday);
        this.f48134d = (TextView) findViewById(C13465R.C13468id.tv_birthday);
        this.f48146p = (FrameLayout) findViewById(C13465R.C13468id.layout_nickname);
        this.f48147q = (FrameLayout) findViewById(C13465R.C13468id.layout_sex);
        this.f48135e = (TextView) findViewById(C13465R.C13468id.tv_sex);
        this.f48146p.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.PersonSetActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PersonSetActivity.this.startActivity(new Intent(PersonSetActivity.this, EditNicknameActivity.class));
            }
        });
        this.f48147q.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.PersonSetActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int sex = JCCoreInterface.getInstance().getJcCoreUserData().getSex();
                PersonSetActivity personSetActivity = PersonSetActivity.this;
                personSetActivity.f48148r = new DialogC13985b(personSetActivity, sex - 1, new DialogC13985b.AbstractC13990a() { // from class: com.toad.jcchat.view.PersonSetActivity.2.1
                    @Override // com.toad.jcchat.widgets.DialogC13985b.AbstractC13990a
                    /* renamed from: a */
                    public void mo25467a(int i) {
                        PersonSetActivity.this.f48140j.put(C16398a.f51275I, Integer.valueOf(i + 1));
                        PersonSetActivity personSetActivity2 = PersonSetActivity.this;
                        personSetActivity2.f48139i.mo25964a(personSetActivity2.f48140j);
                    }
                });
                PersonSetActivity.this.f48148r.m25468b();
            }
        });
        this.f48136f.setText(JCCoreInterface.getInstance().getJcCoreUserData().getNickname());
        TextView textView = this.f48133c;
        textView.setText("" + JCCoreInterface.getInstance().getJcCoreUserData().getId());
        this.f48143m.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.PersonSetActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String trim = PersonSetActivity.this.f48133c.getText().toString().trim();
                ClipboardManager clipboardManager = PersonSetActivity.this.f48145o;
                clipboardManager.setText("" + trim);
                JCCoreApplication.showJcToast("复制成功");
            }
        });
        this.f48138h.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.PersonSetActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PersonSetActivity.this.m25640a(1, new HashMap());
            }
        });
        this.f48141k.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.PersonSetActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PersonSetActivity.this.m25637e();
            }
        });
        this.f48142l.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.PersonSetActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Date stringToDate;
                Calendar calendar = Calendar.getInstance();
                if (!JCCoreHttpInterface.isNull(JCCoreInterface.getInstance().getJcCoreUserData().getBirthday()) && (stringToDate = JCCoreInterface.stringToDate(JCCoreInterface.getInstance().getJcCoreUserData().getBirthday(), "yyyy-MM-dd")) != null) {
                    calendar.setTime(stringToDate);
                }
                Calendar calendar2 = Calendar.getInstance();
                Calendar calendar3 = Calendar.getInstance();
                calendar2.set(1900, 0, 1);
                new TimePickerBuilder(PersonSetActivity.this, new OnTimeSelectListener() { // from class: com.toad.jcchat.view.PersonSetActivity.6.1
                    @Override // p477jc.pickerview.listener.OnTimeSelectListener
                    public void onTimeSelect(Date date, View view2) {
                        String long2Str = DateFormatUtils.long2Str(date.getTime(), false);
                        PersonSetActivity.this.f48140j.put("birthday", long2Str);
                        TextView textView2 = PersonSetActivity.this.f48134d;
                        textView2.setText("" + long2Str);
                        PersonSetActivity personSetActivity = PersonSetActivity.this;
                        personSetActivity.f48139i.mo25964a(personSetActivity.f48140j);
                    }
                }).setSubmitText("保存").setDate(calendar).setRangDate(calendar2, calendar3).setSubmitColor(Color.parseColor("#FFAC48")).setTitleBgColor(-1).isCyclic(false).setTitleText("生日").isShowCancleButton(false).setItemVisibleCount(5).setLineSpacingMultiplier(16.0f).setLabel("", "", "", "时", "分", "秒").setTitleColor(Color.parseColor("#333333")).setDividerColor(-657931).setDividerType(WheelView.DividerType.FILL).isDialog(false).isAlphaGradient(false).build().show();
            }
        });
        this.f48139i = new C13565l(this, this);
        m25638d();
        m25636f();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity, android.support.p019v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, @AbstractC0208af String[] strArr, @AbstractC0208af int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 103) {
            BGAPhotoHelper bGAPhotoHelper = new BGAPhotoHelper(PathUtils.getPathFile());
            this.f48150t = bGAPhotoHelper;
            try {
                startActivityForResult(bGAPhotoHelper.getTakePhotoIntent(), i);
            } catch (Exception unused) {
                BGAPhotoPickerUtil.show(C1908R.string.jccore_bga_pp_not_support_take_photo);
            }
        } else if (i == 101) {
            startActivityForResult(new BGAPhotoPickerActivity.IntentBuilder(this).maxChooseCount(this.f48149s).selectedPhotos(null).pauseOnScroll(false).build(), i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f48136f.setText(JCCoreInterface.getInstance().getJcCoreUserData().getNickname());
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
