package com.duoduo.ui.widgets.FileDialog;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* compiled from: FileListAdapter.java */
/* loaded from: classes.dex */
public class c extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    private ArrayList<com.duoduo.ui.widgets.FileDialog.b> f4470a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private Context f4471b;

    /* renamed from: c  reason: collision with root package name */
    private File f4472c;

    /* renamed from: d  reason: collision with root package name */
    private FileDialogView f4473d;

    /* compiled from: FileListAdapter.java */
    /* loaded from: classes.dex */
    public class a implements Comparator<com.duoduo.ui.widgets.FileDialog.b> {
        public a() {
        }

        /* renamed from: ًًًًٌٍٍََُُِّّّْْْْٖٖٕٕٟٓٔٚٛٛٗٝٞٛٞٓ٘ٞ٘ٞٓ  reason: not valid java name and contains not printable characters */
        private static String m3571(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 23927));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 47706));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 10876));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٌٍَُِِِْْْْْٕٖٜٜٟٟٙٓ٘ٔٝٔٛٔ٘ٙ٘ٝ٘ٙٛٔٙٔ  reason: not valid java name and contains not printable characters */
        private static int m3572(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 500881085;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: a */
        public int compare(com.duoduo.ui.widgets.FileDialog.b bVar, com.duoduo.ui.widgets.FileDialog.b bVar2) {
            if (bVar.isDirectory() != bVar2.isDirectory()) {
                return bVar.isDirectory() ? -1 : 1;
            }
            return bVar.getName().toLowerCase().compareTo(bVar2.getName().toLowerCase());
        }
    }

    /* compiled from: FileListAdapter.java */
    /* loaded from: classes.dex */
    class b {

        /* renamed from: a  reason: collision with root package name */
        FileItemView f4475a;

        b() {
        }

        /* renamed from: ٌٌٍٍََََّٖٕٟٜٟٟٜٗٙ٘ٓٞٝ٘ٞٙٓٓٗ٘ٗٔٝٝٛٗٛٞٝٛ٘  reason: not valid java name and contains not printable characters */
        private static String m3573(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 19402));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 34540));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 40566));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٌََُُِِِّّّْْْٕٖٕٖٟٖٕٟٜٛٝٓٞٓٛٓٗٞ٘ٓٚ  reason: not valid java name and contains not printable characters */
        private static int m3574(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-174373855);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    public c(Context context) {
        this.f4471b = context;
    }

    /* renamed from: ًٍَُُُُِِِِّّّْْْٕٕٟٕٟٕٟٙٓٗٓٓٞٚٔٝٝٗٗ٘ٗ٘ٚ  reason: not valid java name and contains not printable characters */
    private static int m3569(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-859537804);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٍٍَُِّّّّٖٟٟٟٖٕٟٖٖٕٕٕٔٓٞٓٙٓٙٛٝٔٗ٘ٗ٘  reason: not valid java name and contains not printable characters */
    private static String m3570(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 54528));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 1273));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 57641));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void a(ArrayList<com.duoduo.ui.widgets.FileDialog.b> arrayList) {
        this.f4470a = arrayList;
    }

    public FileDialogView b() {
        return this.f4473d;
    }

    public ArrayList<com.duoduo.ui.widgets.FileDialog.b> c() {
        return this.f4470a;
    }

    public ArrayList<File> d() {
        ArrayList<File> arrayList = new ArrayList<>();
        Iterator<com.duoduo.ui.widgets.FileDialog.b> it = this.f4470a.iterator();
        while (it.hasNext()) {
            com.duoduo.ui.widgets.FileDialog.b next = it.next();
            if (next.d()) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public void e() {
        int fileMode = this.f4473d.getFileMode();
        if (fileMode <= 2) {
            Iterator<com.duoduo.ui.widgets.FileDialog.b> it = this.f4470a.iterator();
            while (it.hasNext()) {
                com.duoduo.ui.widgets.FileDialog.b next = it.next();
                if (fileMode != 2 || !next.isDirectory()) {
                    if (fileMode != 1 || next.isDirectory()) {
                        next.a(true);
                    }
                }
            }
            notifyDataSetChanged();
        }
    }

    public void f() {
        Collections.sort(this.f4470a, new a());
    }

    public void g() {
        Iterator<com.duoduo.ui.widgets.FileDialog.b> it = this.f4470a.iterator();
        while (it.hasNext()) {
            it.next().a(false);
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f4470a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i2) {
        return this.f4470a.get(i2);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        b bVar;
        if (view == null) {
            bVar = new b();
            FileItemView fileItemView = new FileItemView(this.f4471b);
            bVar.f4475a = fileItemView;
            fileItemView.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        bVar.f4475a.setFileItem(this.f4470a.get(i2), this, this.f4473d.getFileMode());
        return bVar.f4475a;
    }

    public void h() {
        this.f4473d.b();
    }

    public void a(File file) {
        if (file != null && file.exists() && file.isDirectory() && !file.equals(this.f4472c)) {
            this.f4472c = file;
            this.f4470a.clear();
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (int i2 = 0; i2 < listFiles.length; i2++) {
                    File file2 = listFiles[i2];
                    if (!file2.getName().startsWith(m3570("픮").intern()) && (!file2.isFile() || !(this.f4473d.getFileMode() == 1 || this.f4473d.getFileMode() == 4))) {
                        this.f4470a.add(new com.duoduo.ui.widgets.FileDialog.b(listFiles[i2]));
                    }
                }
            }
            f();
            notifyDataSetChanged();
        }
        this.f4473d.getPathText().setText(file.getAbsolutePath());
    }

    public void a(com.duoduo.ui.widgets.FileDialog.b bVar) {
        int fileMode = this.f4473d.getFileMode();
        if (fileMode > 2) {
            if (fileMode == 5 && bVar.isDirectory()) {
                return;
            }
            if (fileMode != 4 || bVar.isDirectory()) {
                Iterator<com.duoduo.ui.widgets.FileDialog.b> it = this.f4470a.iterator();
                while (it.hasNext()) {
                    com.duoduo.ui.widgets.FileDialog.b next = it.next();
                    if (next.equals(bVar)) {
                        next.a(true);
                    } else {
                        next.a(false);
                    }
                }
            } else {
                return;
            }
        } else if (fileMode == 2 && bVar.isDirectory()) {
            return;
        } else {
            if (fileMode != 1 || bVar.isDirectory()) {
                bVar.a(true);
            } else {
                return;
            }
        }
        notifyDataSetChanged();
    }

    public File a() {
        return this.f4472c;
    }

    public void a(FileDialogView fileDialogView) {
        this.f4473d = fileDialogView;
    }
}
