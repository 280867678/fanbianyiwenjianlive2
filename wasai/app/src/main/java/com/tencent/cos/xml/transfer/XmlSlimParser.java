package com.tencent.cos.xml.transfer;

import android.util.Xml;
import com.tencent.cos.xml.model.tag.CompleteMultipartUploadResult;
import com.tencent.cos.xml.model.tag.CosError;
import com.tencent.cos.xml.model.tag.InitiateMultipartUpload;
import com.tencent.cos.xml.model.tag.ListParts;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class XmlSlimParser {
    public static void parseCompleteMultipartUploadResult(InputStream inputStream, CompleteMultipartUploadResult completeMultipartUploadResult) throws XmlPullParserException, IOException {
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setInput(inputStream, "UTF-8");
        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
            if (eventType == 2) {
                String name = newPullParser.getName();
                if (name.equalsIgnoreCase("Location")) {
                    newPullParser.next();
                    completeMultipartUploadResult.location = newPullParser.getText();
                } else if (name.equalsIgnoreCase("Bucket")) {
                    newPullParser.next();
                    completeMultipartUploadResult.bucket = newPullParser.getText();
                } else if (name.equalsIgnoreCase("Key")) {
                    newPullParser.next();
                    completeMultipartUploadResult.key = newPullParser.getText();
                } else if (name.equalsIgnoreCase("ETag")) {
                    newPullParser.next();
                    completeMultipartUploadResult.eTag = newPullParser.getText();
                }
            }
        }
    }

    public static void parseInitiateMultipartUploadResult(InputStream inputStream, InitiateMultipartUpload initiateMultipartUpload) throws XmlPullParserException, IOException {
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setInput(inputStream, "UTF-8");
        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
            if (eventType == 2) {
                String name = newPullParser.getName();
                if (name.equalsIgnoreCase("Bucket")) {
                    newPullParser.next();
                    initiateMultipartUpload.bucket = newPullParser.getText();
                } else if (name.equalsIgnoreCase("Key")) {
                    newPullParser.next();
                    initiateMultipartUpload.key = newPullParser.getText();
                } else if (name.equalsIgnoreCase("UploadId")) {
                    newPullParser.next();
                    initiateMultipartUpload.uploadId = newPullParser.getText();
                }
            }
        }
    }

    public static void parseListPartsResult(InputStream inputStream, ListParts listParts) throws XmlPullParserException, IOException {
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setInput(inputStream, "UTF-8");
        listParts.parts = new ArrayList();
        ListParts.Owner owner = null;
        ListParts.Initiator initiator = null;
        ListParts.Part part = null;
        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
            switch (eventType) {
                case 2:
                    String name = newPullParser.getName();
                    if (!name.equalsIgnoreCase("Bucket")) {
                        if (!name.equalsIgnoreCase("Encoding-type")) {
                            if (!name.equalsIgnoreCase("Key")) {
                                if (!name.equalsIgnoreCase("UploadId")) {
                                    if (!name.equalsIgnoreCase("Owner")) {
                                        if (!name.equalsIgnoreCase("Initiator")) {
                                            if (!name.equalsIgnoreCase("ID")) {
                                                if (!name.equalsIgnoreCase("DisplayName")) {
                                                    if (!name.equalsIgnoreCase("PartNumberMarker")) {
                                                        if (!name.equalsIgnoreCase("StorageClass")) {
                                                            if (!name.equalsIgnoreCase("NextPartNumberMarker")) {
                                                                if (!name.equalsIgnoreCase("MaxParts")) {
                                                                    if (!name.equalsIgnoreCase("IsTruncated")) {
                                                                        if (!name.equalsIgnoreCase("Part")) {
                                                                            if (!name.equalsIgnoreCase("PartNumber")) {
                                                                                if (!name.equalsIgnoreCase("LastModified")) {
                                                                                    if (!name.equalsIgnoreCase("ETag")) {
                                                                                        if (name.equalsIgnoreCase("Size")) {
                                                                                            newPullParser.next();
                                                                                            part.size = newPullParser.getText();
                                                                                            break;
                                                                                        } else {
                                                                                            break;
                                                                                        }
                                                                                    } else {
                                                                                        newPullParser.next();
                                                                                        part.eTag = newPullParser.getText();
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    newPullParser.next();
                                                                                    part.lastModified = newPullParser.getText();
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                newPullParser.next();
                                                                                part.partNumber = newPullParser.getText();
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            part = new ListParts.Part();
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        newPullParser.next();
                                                                        listParts.isTruncated = Boolean.parseBoolean(newPullParser.getText());
                                                                        break;
                                                                    }
                                                                } else {
                                                                    newPullParser.next();
                                                                    listParts.maxParts = newPullParser.getText();
                                                                    break;
                                                                }
                                                            } else {
                                                                newPullParser.next();
                                                                listParts.nextPartNumberMarker = newPullParser.getText();
                                                                break;
                                                            }
                                                        } else {
                                                            newPullParser.next();
                                                            listParts.storageClass = newPullParser.getText();
                                                            break;
                                                        }
                                                    } else {
                                                        newPullParser.next();
                                                        listParts.partNumberMarker = newPullParser.getText();
                                                        break;
                                                    }
                                                } else {
                                                    newPullParser.next();
                                                    if (owner == null) {
                                                        if (initiator != null) {
                                                            initiator.disPlayName = newPullParser.getText();
                                                            break;
                                                        } else {
                                                            break;
                                                        }
                                                    } else {
                                                        owner.disPlayName = newPullParser.getText();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                newPullParser.next();
                                                if (owner == null) {
                                                    if (initiator != null) {
                                                        initiator.f18785id = newPullParser.getText();
                                                        break;
                                                    } else {
                                                        break;
                                                    }
                                                } else {
                                                    owner.f18786id = newPullParser.getText();
                                                    break;
                                                }
                                            }
                                        } else {
                                            initiator = new ListParts.Initiator();
                                            break;
                                        }
                                    } else {
                                        owner = new ListParts.Owner();
                                        break;
                                    }
                                } else {
                                    newPullParser.next();
                                    listParts.uploadId = newPullParser.getText();
                                    break;
                                }
                            } else {
                                newPullParser.next();
                                listParts.key = newPullParser.getText();
                                break;
                            }
                        } else {
                            newPullParser.next();
                            listParts.encodingType = newPullParser.getText();
                            break;
                        }
                    } else {
                        newPullParser.next();
                        listParts.bucket = newPullParser.getText();
                        break;
                    }
                case 3:
                    String name2 = newPullParser.getName();
                    if (!name2.equalsIgnoreCase("Owner")) {
                        if (!name2.equalsIgnoreCase("Initiator")) {
                            if (name2.equalsIgnoreCase("Part")) {
                                listParts.parts.add(part);
                                part = null;
                                break;
                            } else {
                                break;
                            }
                        } else {
                            listParts.initiator = initiator;
                            initiator = null;
                            break;
                        }
                    } else {
                        listParts.owner = owner;
                        owner = null;
                        break;
                    }
            }
        }
    }

    public static void parseError(InputStream inputStream, CosError cosError) throws XmlPullParserException, IOException {
        XmlPullParser newPullParser = Xml.newPullParser();
        newPullParser.setInput(inputStream, "UTF-8");
        for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
            if (eventType == 2) {
                String name = newPullParser.getName();
                if (name.equalsIgnoreCase("Code")) {
                    newPullParser.next();
                    cosError.code = newPullParser.getText();
                } else if (name.equalsIgnoreCase("Message")) {
                    newPullParser.next();
                    cosError.message = newPullParser.getText();
                } else if (name.equalsIgnoreCase("Resource")) {
                    newPullParser.next();
                    cosError.resource = newPullParser.getText();
                } else if (name.equalsIgnoreCase("RequestId")) {
                    newPullParser.next();
                    cosError.requestId = newPullParser.getText();
                } else if (name.equalsIgnoreCase("TraceId")) {
                    newPullParser.next();
                    cosError.traceId = newPullParser.getText();
                }
            }
        }
    }
}
