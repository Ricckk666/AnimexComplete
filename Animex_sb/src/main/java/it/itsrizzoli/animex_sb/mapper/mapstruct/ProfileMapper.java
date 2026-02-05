package it.itsrizzoli.animex_sb.mapper.mapstruct;

import it.itsrizzoli.animex_sb.dto.ProfileDto;
import it.itsrizzoli.animex_sb.entity.Account;
import it.itsrizzoli.animex_sb.entity.Anime;
import it.itsrizzoli.animex_sb.entity.Profile;
import it.itsrizzoli.animex_sb.entity.ProfileAnime;
import it.itsrizzoli.animex_sb.mapper.BaseMethodMapper;
import org.mapstruct.*;

import java.util.ArrayList;
import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        builder = @Builder(disableBuilder = true))
public interface ProfileMapper extends BaseMethodMapper<Profile, ProfileDto> {

    @Mapping(target = "account", source = "accountId", qualifiedByName = "toAccount")
    @Mapping(target = "profileAnime", source = "animeIds", qualifiedByName = "toProfileAnime")
    Profile toEntity(ProfileDto profileDto);

    @Named("toAccount")
    default Account toAccount(Long accountId){
        if(accountId == null)
            return null;
        return Account.builder()
                .id(accountId)
                .build();
    }

    @Named("toProfileAnime")
    default List<ProfileAnime> toProfileAnime(List<Long> animeIds){
        if(animeIds == null)
            return new ArrayList<>();
        List<ProfileAnime> profileAnimes = new ArrayList<>();
        for(Long animeId: animeIds){
            ProfileAnime profileAnime = new ProfileAnime(null, Anime.builder().id(animeId).build());
            profileAnimes.add(profileAnime);
        }
        return profileAnimes;
    }

    @Mapping(target = "accountId", source = "account", qualifiedByName = "toAccountId")
    @Mapping(target = "animeIds", source = "profileAnime", qualifiedByName = "toAnimeIds")
    ProfileDto toDTO(Profile profile);

    @Named("toAccountId")
    default Long toAccountId(Account account){
        if(account == null)
            return null;
        return account.getId();
    }

    @Named("toAnimeIds")
    default List<Long> toAnimeIds(List<ProfileAnime> profileAnimes){
        if(profileAnimes == null)
            return new ArrayList<>();
        List<Long> animeIds = new ArrayList<>();
        for(ProfileAnime profileAnime: profileAnimes){
            animeIds.add(profileAnime.getAnime().getId());
        }
        return animeIds;
    }
}
