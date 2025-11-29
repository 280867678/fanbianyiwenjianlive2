package com.google.zxing.client.result;

import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public abstract class ResultParser {

    /* renamed from: a */
    public static final ResultParser[] f28131a = {new BookmarkDoCoMoResultParser(), new AddressBookDoCoMoResultParser(), new EmailDoCoMoResultParser(), new AddressBookAUResultParser(), new VCardResultParser(), new BizcardResultParser(), new VEventResultParser(), new EmailAddressResultParser(), new SMTPResultParser(), new TelResultParser(), new SMSMMSResultParser(), new SMSTOMMSTOResultParser(), new GeoResultParser(), new WifiResultParser(), new URLTOResultParser(), new URIResultParser(), new ISBNResultParser(), new ProductResultParser(), new ExpandedProductResultParser(), new VINResultParser()};

    /* renamed from: b */
    public static final Pattern f28132b = Pattern.compile("\\d+");

    /* renamed from: c */
    public static final Pattern f28133c = Pattern.compile("&");

    /* renamed from: d */
    public static final Pattern f28134d = Pattern.compile("=");
}
