package com.duoduo.ui.widgets.FileDialog;

import android.content.Context;
import android.os.Environment;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class FileDialogView extends FrameLayout implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    private c f4436a;

    /* renamed from: b  reason: collision with root package name */
    private ListView f4437b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f4438c;

    /* renamed from: d  reason: collision with root package name */
    private ImageButton f4439d;

    /* renamed from: e  reason: collision with root package name */
    private CheckBox f4440e;

    /* renamed from: f  reason: collision with root package name */
    private int f4441f = 0;

    /* renamed from: g  reason: collision with root package name */
    private String f4442g = m3553("瓜").intern();

    /* renamed from: h  reason: collision with root package name */
    private Button f4443h;

    /* renamed from: i  reason: collision with root package name */
    private Button f4444i;

    public FileDialogView(Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
        ((LayoutInflater) context.getSystemService(m3553("璟㾣ውﾐ璆㾶ያﾖ璝㾤ዘﾞ璇㾧\u12c6").intern())).inflate(m3554(-1077100414), this);
        this.f4437b = (ListView) findViewById(R.id.listview_dialog_file);
        this.f4438c = (TextView) findViewById(R.id.edittext_dialog_file_path);
        this.f4439d = (ImageButton) findViewById(R.id.imagebutton_dialog_file_back);
        this.f4440e = (CheckBox) findViewById(R.id.checkbox_dialog_file_all);
        this.f4443h = (Button) findViewById(R.id.button_dialog_file_cancel);
        this.f4444i = (Button) findViewById(R.id.button_dialog_file_ok);
        this.f4439d.setOnClickListener(this);
        this.f4443h.setOnClickListener(this);
        this.f4444i.setOnClickListener(this);
        this.f4440e.setOnCheckedChangeListener(this);
        this.f4438c.setKeyListener(null);
        this.f4436a = new c(context);
        this.f4436a.a(this);
        this.f4437b.setAdapter((ListAdapter) this.f4436a);
    }

    private void c() {
        File a2 = this.f4436a.a();
        if (a2 != null && a2.getParentFile() != null) {
            a(a2.getParentFile());
        }
    }

    private void d() {
        this.f4436a.e();
    }

    private void e() {
        this.f4436a.g();
    }

    /* renamed from: ٍٍََُُُُِِِّّْٖٜٕٟٕٜٜٕ٘ٚٔٔٚٙٙٗٙٝ٘ٙٛٔٔٔٓٞ  reason: not valid java name and contains not printable characters */
    private static String m3553(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 29939));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 16322));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4788));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٌٍَََُُِِّّْْٟٖٜٕٖٜٟٙٛ٘ٗٛٓٝٓٔ٘ٞٗٛٛٓٓ  reason: not valid java name and contains not printable characters */
    private static int m3554(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1659499840);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void b() {
        this.f4440e.setOnCheckedChangeListener(null);
        this.f4440e.setChecked(false);
        this.f4440e.setOnCheckedChangeListener(this);
    }

    public int getFileMode() {
        return this.f4441f;
    }

    public String getInitialPath() {
        return this.f4442g;
    }

    public TextView getPathText() {
        return this.f4438c;
    }

    public CheckBox getSelectAllButton() {
        return this.f4440e;
    }

    public ArrayList<File> getSelectedFiles() {
        ArrayList<File> arrayList = new ArrayList<>();
        if (this.f4436a.d().size() > 0) {
            return this.f4436a.d();
        }
        if (this.f4441f != 4) {
            return arrayList;
        }
        arrayList.add(this.f4436a.a());
        return arrayList;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (this.f4440e.isChecked()) {
            d();
        } else {
            e();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.imagebutton_dialog_file_back) {
            c();
        }
    }

    public void setFileMode(int i2) {
        this.f4441f = i2;
        if (i2 > 2) {
            this.f4440e.setVisibility(8);
        } else {
            this.f4440e.setVisibility(0);
        }
    }

    public void setInitialPath(String str) {
        this.f4442g = str;
    }

    public FileDialogView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public FileDialogView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(context);
    }

    public void a(File file) {
        if (!file.exists() || !file.isDirectory()) {
            file = Environment.getExternalStorageDirectory();
        }
        this.f4436a.a(file);
    }

    public void a(String str) {
        a(new File(str));
    }

    public void a() {
        a(this.f4442g);
    }
}
