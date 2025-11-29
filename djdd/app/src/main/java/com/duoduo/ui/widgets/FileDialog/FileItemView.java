package com.duoduo.ui.widgets.FileDialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import java.io.File;

/* loaded from: classes.dex */
public class FileItemView extends FrameLayout implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* renamed from: e  reason: collision with root package name */
    private c f4449e;

    /* renamed from: h  reason: collision with root package name */
    private b f4452h;

    /* renamed from: f  reason: collision with root package name */
    private int f4450f = 0;

    /* renamed from: g  reason: collision with root package name */
    private boolean f4451g = true;

    /* renamed from: a  reason: collision with root package name */
    private ImageView f4445a = (ImageView) findViewById(R.id.image_file_icon);

    /* renamed from: b  reason: collision with root package name */
    private TextView f4446b = (TextView) findViewById(R.id.text_file_title);

    /* renamed from: d  reason: collision with root package name */
    private ViewGroup f4448d = (ViewGroup) findViewById(R.id.rootFileItemView);

    /* renamed from: c  reason: collision with root package name */
    private CheckBox f4447c = (CheckBox) findViewById(R.id.checkbox_file_item_select);

    public FileItemView(Context context) {
        super(context);
        ((LayoutInflater) context.getSystemService(m3556("惽\ud826瀯ﾐ惤\ud833瀉ﾖ惿\ud821瀺ﾞ惥\ud822瀤").intern())).inflate(m3555(1996753242), this);
        setOnClickListener(this);
    }

    /* renamed from: ًٌٌٍٍَََََََُّّّْْْْٜٖٕٖٕٗٙٝٞٙٚٚٔٞٙٚٓٝٞٙ  reason: not valid java name and contains not printable characters */
    private static int m3555(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1200343288);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍٍِِّْْْٕٖٟٕٜٕٜٞٔٙٔٝ٘٘ٙٝٞٔٚٝ٘ٔٞٝٙٝٓ٘  reason: not valid java name and contains not printable characters */
    private static String m3556(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24721));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 55367));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 28758));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void a() {
        this.f4449e.a((File) this.f4452h);
    }

    public void b() {
        if (!this.f4451g) {
            return;
        }
        if (this.f4452h.d()) {
            b bVar = this.f4452h;
            bVar.a(!bVar.d());
            c();
            this.f4449e.h();
            return;
        }
        this.f4449e.a(this.f4452h);
    }

    public void c() {
        if (this.f4452h.d()) {
            this.f4448d.setBackgroundResource(m3555(1996490871));
        } else {
            this.f4448d.setBackgroundResource(m3555(1996490869));
        }
        this.f4447c.setOnCheckedChangeListener(null);
        this.f4447c.setChecked(this.f4452h.d());
        this.f4447c.setOnCheckedChangeListener(this);
    }

    public c getAdapter() {
        return this.f4449e;
    }

    public b getFileItem() {
        return this.f4452h;
    }

    public int getFileMode() {
        return this.f4450f;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (z) {
            this.f4449e.a(this.f4452h);
            return;
        }
        this.f4452h.a(false);
        this.f4448d.setBackgroundResource(m3555(1996490869));
        this.f4449e.h();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.checkbox_file_item_select) {
            return;
        }
        if (this.f4452h.isDirectory()) {
            a();
        } else {
            b();
        }
    }

    public void setFileItem(b bVar, c cVar, int i2) {
        this.f4452h = bVar;
        this.f4449e = cVar;
        this.f4450f = i2;
        this.f4445a.setImageResource(bVar.b());
        this.f4446b.setText(bVar.getName());
        c();
        if (!bVar.isDirectory() && (i2 == 1 || i2 == 4)) {
            this.f4447c.setEnabled(false);
            this.f4451g = false;
            this.f4447c.setOnCheckedChangeListener(null);
        } else if (!bVar.isDirectory() || !(i2 == 2 || i2 == 5)) {
            this.f4451g = true;
            this.f4447c.setEnabled(true);
            this.f4447c.setOnCheckedChangeListener(this);
        } else {
            this.f4447c.setEnabled(false);
            this.f4451g = false;
            this.f4447c.setOnCheckedChangeListener(null);
        }
    }
}
