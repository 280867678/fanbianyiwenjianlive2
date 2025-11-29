package com.wilbur.clingdemo.p438c;

import android.util.Log;
import org.fourthline.cling.support.contentdirectory.AbstractContentDirectoryService;
import org.fourthline.cling.support.contentdirectory.ContentDirectoryErrorCode;
import org.fourthline.cling.support.contentdirectory.ContentDirectoryException;
import org.fourthline.cling.support.contentdirectory.DIDLParser;
import org.fourthline.cling.support.model.BrowseFlag;
import org.fourthline.cling.support.model.BrowseResult;
import org.fourthline.cling.support.model.DIDLContent;
import org.fourthline.cling.support.model.SortCriterion;
import org.fourthline.cling.support.model.container.Container;
import org.fourthline.cling.support.model.item.Item;

/* renamed from: com.wilbur.clingdemo.c.a */
/* loaded from: classes5.dex */
public class C16611a extends AbstractContentDirectoryService {

    /* renamed from: a */
    private static final String f52195a = "MediaServer-CDS";

    @Override // org.fourthline.cling.support.contentdirectory.AbstractContentDirectoryService
    public BrowseResult browse(String str, BrowseFlag browseFlag, String str2, long j, long j2, SortCriterion[] sortCriterionArr) throws ContentDirectoryException {
        try {
            DIDLContent dIDLContent = new DIDLContent();
            C16612b a = C16613c.m22218a(str);
            Log.v(f52195a, "someone's browsing id: " + str);
            if (a == null) {
                return new BrowseResult("", 0L, 0L);
            }
            if (a.m22220e()) {
                dIDLContent.addItem(a.m22222c());
                Log.v(f52195a, "returing item: " + a.m22222c().getTitle());
                return new BrowseResult(new DIDLParser().generate(dIDLContent), 1L, 1L);
            } else if (browseFlag == BrowseFlag.METADATA) {
                dIDLContent.addContainer(a.m22223b());
                Log.v(f52195a, "returning metadata of container: " + a.m22223b().getTitle());
                return new BrowseResult(new DIDLParser().generate(dIDLContent), 1L, 1L);
            } else {
                for (Container container : a.m22223b().getContainers()) {
                    dIDLContent.addContainer(container);
                    Log.v(f52195a, "getting child container: " + container.getTitle());
                }
                for (Item item : a.m22223b().getItems()) {
                    dIDLContent.addItem(item);
                    Log.v(f52195a, "getting child item: " + item.getTitle());
                }
                return new BrowseResult(new DIDLParser().generate(dIDLContent), a.m22223b().getChildCount().intValue(), a.m22223b().getChildCount().intValue());
            }
        } catch (Exception e) {
            throw new ContentDirectoryException(ContentDirectoryErrorCode.CANNOT_PROCESS, e.toString());
        }
    }

    @Override // org.fourthline.cling.support.contentdirectory.AbstractContentDirectoryService
    public BrowseResult search(String str, String str2, String str3, long j, long j2, SortCriterion[] sortCriterionArr) throws ContentDirectoryException {
        return super.search(str, str2, str3, j, j2, sortCriterionArr);
    }
}
