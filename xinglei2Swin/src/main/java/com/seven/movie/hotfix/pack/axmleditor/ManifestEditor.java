package com.seven.movie.hotfix.pack.axmleditor;

import com.common.use.util.StringUtils;
import com.seven.movie.commonsdk.BuildConfig;
import com.seven.movie.hotfix.pack.axmleditor.decode.AXMLDoc;
import com.seven.movie.hotfix.pack.axmleditor.editor.ApplicationInfoEditor;
import com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor;
import com.seven.movie.hotfix.pack.axmleditor.editor.MetaDataEditor;
import com.seven.movie.hotfix.pack.axmleditor.editor.PackageInfoEditor;
import com.seven.movie.hotfix.pack.axmleditor.editor.PackageInfoEditor.EditorInfo;
import com.seven.movie.hotfix.pack.axmleditor.editor.PermissionUDEditor;
import com.seven.movie.hotfix.pack.axmleditor.editor.ProviderAutoEditor;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class ManifestEditor {
    private String manifestPath;
    private String newPackageName;
    private String oldPackageName;

    public ManifestEditor(String str) {
        this.manifestPath = str;
    }

    public void changePackageName(String str, String str2) {
        this.oldPackageName = str;
        this.newPackageName = str2;
        try {
            str = new AXMLDoc();
            str.parse(new FileInputStream(this.manifestPath));
            changePackageInfo(str);
            changeProvider(str);
            changeUsesPermission(str);
            str.build(new FileOutputStream(this.manifestPath));
            str.release();
        } catch (String str3) {
            str3.printStackTrace();
        }
    }

    public void changeLibraryVersion() {
        try {
            AXMLDoc aXMLDoc = new AXMLDoc();
            aXMLDoc.parse(new FileInputStream(this.manifestPath));
            changeLibraryVersion(aXMLDoc);
            aXMLDoc.build(new FileOutputStream(this.manifestPath));
            aXMLDoc.release();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void changePackageName(String str, String str2, String str3) {
        this.oldPackageName = str;
        this.newPackageName = str2;
        try {
            str = new AXMLDoc();
            str.parse(new FileInputStream(this.manifestPath));
            changePackageInfo(str);
            changeProvider(str);
            changeUsesPermission(str);
            str.build(new FileOutputStream(str3));
            str.release();
        } catch (String str4) {
            str4.printStackTrace();
        }
    }

    private void changePackageInfo(AXMLDoc aXMLDoc) {
        BaseEditor packageInfoEditor = new PackageInfoEditor(aXMLDoc);
        aXMLDoc = new EditorInfo();
        String str = this.newPackageName;
        if (!(str == null || str.equals("") || !this.newPackageName.contains("."))) {
            aXMLDoc.setPackageName(this.newPackageName);
        }
        packageInfoEditor.setEditorInfo(aXMLDoc);
        packageInfoEditor.commit();
    }

    private void changeProvider(AXMLDoc aXMLDoc) {
        BaseEditor providerAutoEditor = new ProviderAutoEditor(aXMLDoc);
        providerAutoEditor.setEditorInfo(new ProviderAutoEditor.EditorInfo(this.oldPackageName, this.newPackageName));
        providerAutoEditor.commit();
    }

    private void changeUsesPermission(AXMLDoc aXMLDoc) {
        BaseEditor permissionUDEditor = new PermissionUDEditor(aXMLDoc);
        permissionUDEditor.setEditorInfo(new PermissionUDEditor.EditorInfo(this.oldPackageName, this.newPackageName));
        permissionUDEditor.commit();
    }

    private void appEditor(AXMLDoc aXMLDoc, String str) {
        if (!StringUtils.isEmpty(str)) {
            BaseEditor applicationInfoEditor = new ApplicationInfoEditor(aXMLDoc);
            applicationInfoEditor.setEditorInfo(new ApplicationInfoEditor.EditorInfo(str, false));
            applicationInfoEditor.commit();
        }
    }

    private void changeLibraryVersion(AXMLDoc aXMLDoc) {
        BaseEditor metaDataEditor = new MetaDataEditor(aXMLDoc);
        metaDataEditor.setEditorInfo(new MetaDataEditor.EditorInfo("com.dependent.library", BuildConfig.INSTALL_EXTENAL_VERSION));
        metaDataEditor.commit();
    }
}
