package net.torosamy.torosamyItem.config;

import net.torosamy.torosamyCore.config.IConfigManage;

import java.util.List;

public class MainConfig implements IConfigManage {
    public List<String> blackContainer;
    public String amountError;
    public Boolean removeUnloadItem;
    public String resourcePackSha;
    public String resourcePackUrl;
    public String resourcePackUuid;
    public Boolean resourcePackEnable;
//    public Boolean removeUnknownCustomItem;
}
