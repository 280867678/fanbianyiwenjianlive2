package com.seven.movie.hotfix.pack.axmleditor;

import com.common.use.util.StringUtils;
import com.seven.movie.commonsdk.BuildConfig;
import com.seven.movie.hotfix.pack.axmleditor.decode.AXMLDoc;
import com.seven.movie.hotfix.pack.axmleditor.editor.ApplicationInfoEditor;
import com.seven.movie.hotfix.pack.axmleditor.editor.MetaDataEditor;
import com.seven.movie.hotfix.pack.axmleditor.editor.PackageInfoEditor;
import com.seven.movie.hotfix.pack.axmleditor.editor.PermissionUDEditor;
import com.seven.movie.hotfix.pack.axmleditor.editor.ProviderAutoEditor;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/* loaded from: classes12.dex */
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
            AXMLDoc aXMLDoc = new AXMLDoc();
            aXMLDoc.parse(new FileInputStream(this.manifestPath));
            changePackageInfo(aXMLDoc);
            changeProvider(aXMLDoc);
            changeUsesPermission(aXMLDoc);
            aXMLDoc.build(new FileOutputStream(this.manifestPath));
            aXMLDoc.release();
        } catch (Exception e) {
            e.printStackTrace();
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
            AXMLDoc aXMLDoc = new AXMLDoc();
            aXMLDoc.parse(new FileInputStream(this.manifestPath));
            changePackageInfo(aXMLDoc);
            changeProvider(aXMLDoc);
            changeUsesPermission(aXMLDoc);
            aXMLDoc.build(new FileOutputStream(str3));
            aXMLDoc.release();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void changePackageInfo(AXMLDoc aXMLDoc) {
        PackageInfoEditor packageInfoEditor = new PackageInfoEditor(aXMLDoc);
        PackageInfoEditor.EditorInfo editorInfo = new PackageInfoEditor.EditorInfo();
        String str = this.newPackageName;
        if (str != null && !str.equals("") && this.newPackageName.contains(".")) {
            editorInfo.setPackageName(this.newPackageName);
        }
        packageInfoEditor.setEditorInfo(editorInfo);
        packageInfoEditor.commit();
    }

    private void changeProvider(AXMLDoc aXMLDoc) {
        ProviderAutoEditor providerAutoEditor = new ProviderAutoEditor(aXMLDoc);
        providerAutoEditor.setEditorInfo(new ProviderAutoEditor.EditorInfo(this.oldPackageName, this.newPackageName));
        providerAutoEditor.commit();
    }

    private void changeUsesPermission(AXMLDoc aXMLDoc) {
        PermissionUDEditor permissionUDEditor = new PermissionUDEditor(aXMLDoc);
        permissionUDEditor.setEditorInfo(new PermissionUDEditor.EditorInfo(this.oldPackageName, this.newPackageName));
        permissionUDEditor.commit();
    }

    private void appEditor(AXMLDoc aXMLDoc, String str) {
        if (!StringUtils.isEmpty(str)) {
            ApplicationInfoEditor applicationInfoEditor = new ApplicationInfoEditor(aXMLDoc);
            applicationInfoEditor.setEditorInfo(new ApplicationInfoEditor.EditorInfo(str, false));
            applicationInfoEditor.commit();
        }
    }

    private void changeLibraryVersion(AXMLDoc aXMLDoc) {
        MetaDataEditor metaDataEditor = new MetaDataEditor(aXMLDoc);
        metaDataEditor.setEditorInfo(new MetaDataEditor.EditorInfo("com.dependent.library", BuildConfig.INSTALL_EXTENAL_VERSION));
        metaDataEditor.commit();
    }
}
