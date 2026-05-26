package controllers;

import enums.*;
import models.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;

public class GameMenuController {

    public void showTurn(StringBuilder result){
        result.append(Farm.getCurrentAnimal().getName() +
                " [" +
                Farm.getCurrentAnimal().getId() +
                "] >");
    }

    public Result showTurn(){
        return new Result(
                true,
                Farm.getCurrentAnimal().getName() +
                        " [" +
                        Farm.getCurrentAnimal().getId() +
                        "] >",false
        );    }

    public Result showDetails() {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < Farm.animals.size(); i++) {

            Animal animal = Farm.animals.get(i);

            result.append(
                    String.format(
                            "------------------\n" +
                                    "ID = %d\n" +
                                    "Name = %s\n" +
                                    "Type = %s\n" +
                                    "Role = %s\n" +
                                    "\n" +
                                    "Fullness = %.1f\n" +
                                    "\n" +
                                    "Rebellious = %s\n" +
                                    "Liar = %s\n" +
                                    "Corrupt = %s\n" +
                                    "Lazy = %s\n" +
                                    "\n" +
                                    "Political Opinions:\n" +
                                    "democracy = %.1f\n" +
                                    "communism = %.1f\n" +
                                    "dictatorship = %.1f\n" +
                                    "\n" +
                                    "Type Opinions:\n" +
                                    "dog = %.1f\n" +
                                    "horse = %.1f\n" +
                                    "pig = %.1f\n" +
                                    "sheep = %.1f\n" +
                                    "cow = %.1f",

                            animal.getId(),
                            animal.getName(),
                            animal.getType().getNameOfType(),
                            animal.getRole().getName(),

                            animal.getFullness(),

                            animal.isRebellious(),
                            animal.isLiar(),
                            animal.isCorrupt(),
                            animal.isLazy(),

                            animal.getOpinionToSystem().get(FarmSystem.DEMOCRACY),
                            animal.getOpinionToSystem().get(FarmSystem.COMMUNISM),
                            animal.getOpinionToSystem().get(FarmSystem.DICTATORSHIP),

                            animal.getOpinionToAnimal().get(enums.Type.DOG),
                            animal.getOpinionToAnimal().get(enums.Type.HORSE),
                            animal.getOpinionToAnimal().get(enums.Type.PIG),
                            animal.getOpinionToAnimal().get(enums.Type.SHEEP),
                            animal.getOpinionToAnimal().get(enums.Type.COW)
                    )
            );


                result.append("\n");

        }

        return new Result(true, result.toString(),false);
    }
    private boolean flag = false ;
    public void endOfTheDay1(StringBuilder result){
        if(Farm.day==2&& (Farm.governor==null|| Farm.system==null)) {
            Farm.day-- ;
            return;
        }
        if(Farm.day==2&&!flag) {
            flag = true ;
            Farm.day-- ;
            return;
        }

        for(Animal s : Farm.animals){
            if(s.isTheyEverAssumeHimLazy()) {
                if(isLazyTrue(s)){
                    s.setLazy(true);
                    applyRumorEffects(getanimalint(s.getIdOfAssumer()),s, RumorType.LAZY,true) ;
                }
                else applyRumorEffects(getanimalint(s.getIdOfAssumer()),s, RumorType.LAZY,false);
            }
        }

        result.append(String.format("=== Day %d has ended ===\n", Farm.day));
        if(Farm.day!=1) result.append("\n") ;

        if (Farm.day == 1) {
            Farm.currentPhase = Phase.POLITICAL_VOTE;
            result.append("Voting for the Political System Begins\n\n");
        }

    }
    private Animal getanimalint(int id){
        for(Animal animal : Farm.animals){
            if(animal.getId() == id) return  animal ;
        }
         return null ;
    }

    public Result votingForGov(String tong,Animal animal){
        if(!tong.matches("democracy|dictatorship|communism")) return new Result(false, "Invalid political system.",false);
        switch (tong.trim()){
            case "democracy": animal.setSystemChoice(FarmSystem.DEMOCRACY)  ; break;
            case "dictatorship":animal.setSystemChoice(FarmSystem.DICTATORSHIP)  ;  animal.setDictatorshipVoteOrder(Farm.dictatorshipVotesCount++); break;
            case "communism" :animal.setSystemChoice(FarmSystem.COMMUNISM)  ; break;
            default:  return new Result(false, "Invalid political system.",false);
        }
        StringBuilder result = new StringBuilder() ;
        result.append("Your vote registered successfully") ;
        if(Farm.animals.get(Farm.animals.size()-1).getSystemChoice()!= null)
            showGovChosen(result) ;
        if(Farm.system!=null&&Farm.system != FarmSystem.DEMOCRACY) {
            showTheChosenGovInDC(result);
            Farm.currentPhase =Phase.NORMAL ;
        } else if (Farm.system!= null&&Farm.system==FarmSystem.DEMOCRACY) {
            Farm.currentPhase=Phase.GOVERNOR_VOTE;
        }
        return new Result(true,result.toString(),true);

    }

    public void showGovChosen(StringBuilder result){
        int democracy = 0 ;
        int dictatorship = 0 ;
        int communism = 0;
        for (Animal k : Farm.animals){
            switch (k.getSystemChoice()){
                case DEMOCRACY : democracy++ ; break;
                case DICTATORSHIP: dictatorship++ ; break;
                case COMMUNISM: communism++ ; break;
                default: continue;
            }
        }
        String gov;
        int amount ;
        FarmSystem mySystem ;
        if (democracy >= dictatorship) {
            if (democracy >= communism) {
                gov = "democracy";
                mySystem = FarmSystem.DEMOCRACY ;
                Farm.system = mySystem ;

                amount = democracy ;
            } else {
                gov = "communism";
                amount= communism;
                mySystem = FarmSystem.COMMUNISM ;
                Farm.system = mySystem ;



            }
        } else {
            if (dictatorship > communism) {
                gov = "dictatorship";

                mySystem = FarmSystem.DICTATORSHIP ;
                Farm.system = mySystem ;


                amount = dictatorship ;
            } else {
                gov = "communism";
                amount= communism;
                mySystem = FarmSystem.COMMUNISM ;
                Farm.system = mySystem ;
            }
        }

        Farm.system = mySystem ;
        if(Farm.system == FarmSystem.DEMOCRACY)
            Farm.currentPhase = Phase.GOVERNOR_VOTE;
        else
            Farm.currentPhase = Phase.NORMAL;
        result.append("\nPolitical system selected: " + gov);

    }
    private Animal getAnimalById(String id){
        for(Animal animal: Farm.animals){
            if(animal.getId() == Integer.parseInt(id.trim())) return animal ;
        }
        return null ;
    }
    public void showTheChosenGovInDC(StringBuilder result){
        if(Farm.system==FarmSystem.COMMUNISM) {
            chooseGovernorDictatorship(result) ;
        } else if(Farm.system==FarmSystem.DICTATORSHIP){
            chooseGovernorCommunism(result); ;
        }
    }

    public Result votingForGovernorDemocracySystem(Animal animal , String voteId){
        Animal animalChosen = getAnimalById(voteId) ;
        if(animalChosen == null) return new Result(false,"Animal not found.",false) ;
        animalChosen.setVoteCount(animalChosen.getVoteCount()+1);
        StringBuilder result = new StringBuilder() ;
        result.append("Your vote registered successfully") ;

        if(Farm.turnIndex == Farm.animals.size()-1) {
            theResultOfGovernorInDemocracySystem(result);
            Farm.currentPhase = Phase.NORMAL ;
        }
        return new Result(
                true,
                result.toString(),true
        );
    }
    public void theResultOfGovernorInDemocracySystem(StringBuilder result){
        Animal topAnimal=null;
        topAnimal = Farm.animals.stream()
                .sorted(
                        Comparator
                                .comparingInt(Animal::getVoteCount)
                                .reversed()
                                .thenComparingInt(Animal::getId)
                )
                .findFirst()
                .orElse(null);


        topAnimal.setRole(Role.GOVERNOR);
        Farm.governmentsHistory.add(
                new GovernorRecord(
                        topAnimal,
                        Farm.system,
                        Farm.day
                )
        );
        Farm.governor = topAnimal ;
        result.append("\nThe first governor is: "+topAnimal.getName()) ;
        Farm.currentPhase =Phase.NORMAL ;

    }
    public void chooseGovernorCommunism(StringBuilder result) {

        Animal bestAnimal = null;
        double bestScore = -1;

        for (Animal candidate : Farm.animals) {

            if (candidate.getRole() != Role.WORKER)
                continue;

            double score = 0;

            for (Animal voter : Farm.animals) {
                score += voter
                        .getOpinionToAnimal()
                        .get(candidate.getType());
            }

            if (bestAnimal == null) {
                bestAnimal = candidate;
                bestScore = score;
                continue;
            }

            if (score > bestScore) {
                bestAnimal = candidate;
                bestScore = score;
            }

            else if (score == bestScore) {

                int candidateWork =
                        candidate.getWorkHours().get(1)== null
                                ? 0
                                : candidate.getWorkHours().get(1);

                int bestWork =
                        bestAnimal.getWorkHours().isEmpty()
                                ? 0
                                : bestAnimal.getWorkHours().get(1);

                if (candidateWork < bestWork) {
                    bestAnimal = candidate;
                }

                else if (candidateWork == bestWork) {

                    if (candidate.getId() < bestAnimal.getId()) {
                        bestAnimal = candidate;
                    }
                }
            }
        }

        bestAnimal.setRole(Role.GOVERNOR);

        Farm.governor = bestAnimal;

        Farm.governmentsHistory.add(
                new GovernorRecord(
                        bestAnimal,
                        Farm.system,
                        Farm.day
                )
        );

        result.append(
                "\nThe first governor is: "
                        + bestAnimal.getName()
        );
        Farm.currentPhase =Phase.NORMAL ;
    }
    public void chooseGovernorDictatorship(StringBuilder result) {

        Animal bestAnimal = null;
        double bestScore = -1;

        for (Animal candidate : Farm.animals) {

            if (candidate.getSystemChoice()
                    != FarmSystem.DICTATORSHIP)
                continue;

            double score = 0;

            for (Animal voter : Farm.animals) {

                score += voter
                        .getOpinionToAnimal()
                        .get(candidate.getType());
            }

            if (bestAnimal == null) {
                bestAnimal = candidate;
                bestScore = score;
                continue;
            }

            if (score > bestScore) {
                bestAnimal = candidate;
                bestScore = score;
            }

            else if (score == bestScore) {

                if (candidate.getDictatorshipVoteOrder()
                        <
                        bestAnimal.getDictatorshipVoteOrder()) {

                    bestAnimal = candidate;
                }
            }
        }

        bestAnimal.setRole(Role.GOVERNOR);

        Farm.governor = bestAnimal;

        Farm.governmentsHistory.add(
                new GovernorRecord(
                        bestAnimal,
                        Farm.system,
                        Farm.day
                )
        );

        result.append(

                "The first governor is: "
                        + bestAnimal.getName()
        );
        Farm.currentPhase = Phase.NORMAL;
    }
    public Result work(String workHoursStr) {
        Animal animal = Farm.getCurrentAnimal();
        int hours;
        try {
            hours = Integer.parseInt(workHoursStr.trim());
        } catch (Exception e) {
            animal.getWorkHours().add(Farm.day , 0 ); ;
            return new Result(false, "Invalid working hours." , true);
        }

        if (hours < 0) {
            animal.getWorkHours().add(Farm.day,0) ;
            return new Result(false, "Invalid working hours.",true);
        }
        StringBuilder result = new StringBuilder() ;

        animal.getWorkHours().add(Farm.day,hours);

        double newFullness =
                animal.getFullness() - (hours * animal.getFullnessRate());

        animal.setFullness(newFullness);
        result.append("The future will be held on your shoulders!") ;

        if(!animal.isDead()) {
            double newPop =
                    animal.getPopRate() * hours;

            animal.setPopularity(
                    Math.min(100,
                            animal.getPopularity() + newPop)
            );
        }


        if (animal.isDead()) {
            if(animal.getRole()!= Role.GOVERNOR)
                result.append(String.format(
                        "\nYou have died.\nFarewell, %s.\nID: %d",
                        animal.getName(),
                        animal.getId()
                ))  ; else {
                result.append("The farm bids you farewell "+animal.getName()+", "+animal.getId()+"\n" +
                        "Your rule has ended.\n" +
                        "All animals are equal...\n" +
                        "But "+Farm.sheriff.getName()+" (ID: "+Farm.sheriff.getId()+") is now more equal than others.") ;
                if (Farm.sheriff != null) {
                    Animal newGov = Farm.sheriff;
                    newGov.setRole(Role.GOVERNOR);

                    Farm.governor = newGov;

                    Farm.governmentsHistory.add(
                            new GovernorRecord(newGov, Farm.system, Farm.day)
                    );
                }
            }

            Farm.animals.remove(animal);
            Farm.turnIndex -- ;

            if (animal == Farm.sheriff) {
                Farm.sheriff = null;
                Farm.hasChosenSheriffToday = false ;
            }
            if (Farm.turnIndex >= Farm.animals.size()) {
                Farm.turnIndex = 0;
            }
            if(Farm.animals.size()<4) {
                result.append("\nNot enough animals to continue the game.\n" +
                        "Game over.") ;
                resetGame();
            }

        }

        return new Result(
                true,
                result.toString() ,true
        );

    }
    private void resetGame() {

        Farm.animals.clear();

        Farm.menu = Menu.MAIN;

        Farm.system = null;
        Farm.makeRules();

        Farm.governor = null;

        Farm.sheriff = null;

        Farm.turnIndex = 0;

        Farm.lastIdAdded = 1;

        Farm.day = 1;

        Farm.tradeRate = 0;

        Farm.dictatorshipVotesCount = 0;

        Farm.currentPhase = Phase.NORMAL;

        Farm.rules.clear();

        Farm.governmentsHistory.clear();

        Farm.hasChosenSheriffToday = false;
    }
    public void backToMainMenu() {

        resetGame();

    }
    public Result spreadRumor( String targetIdStr, String rumorStr) {
        Animal sender = Farm.getCurrentAnimal() ;
        if (sender.getRole() != Role.PROPAGANDA)
            return new Result(false, "Only propaganda can spread rumors." ,true);

        Animal target = getAnimalById(targetIdStr);
        if (target == null || target.isDead())
            return new Result(false, "Target not found.",true);

        RumorType rumor = RumorType.from(rumorStr);
        if (rumor == null)
            return new Result(false, "Invalid rumor type.",true);

        if (rumor == RumorType.CORRUPT && target != Farm.sheriff)
            return new Result(false, "Corrupt rumor just can be spread for Sheriff.",true);

        if (rumor == RumorType.LIAR && target.getRole() != Role.PROPAGANDA)
            return new Result(false, "Liar rumor just can be spread for Propaganda.",true);

        boolean isTrue = evaluateRumor(target, rumor,sender.getId());

        applyRumorEffects(sender, target, rumor, isTrue);

        if (!isTrue) {
            sender.setLiar(true);
        }

        return new Result(true,
                "The rumor spread successfully. Result: " + isTrue , true);
    }
    private boolean evaluateRumor(Animal target, RumorType rumor,int id) {

        switch (rumor) {

            case REBELLIOUS:
                return target.isRebellious();

            case LIAR:
                return target.isLiar();

            case CORRUPT:
                return target.getId() == Farm.sheriff.getId()
                        && Farm.tradeRate > 50;

            case LAZY:
                target.setIdOfAssumer(id);
                return isLazyTrue(target);

            default:
                return false;
        }
    }
    private boolean isLazyTrue(Animal target) {


        int sum = 0;
        target.setTheyEverAssumeHimLazy(true); ;

        ArrayList<Integer> hours = target.getWorkHours();

        int n = hours.size();

        if (n == 0) return true;

        if (hours.get(n - 1) == 0) {
            for (int i = Math.max(0, n - 4); i < n-1; i++) {
                sum += hours.get(i);
            }
        } else {
            for (int i = Math.max(0, n - 3); i < n; i++) {
                sum += hours.get(i);
            }
        }

        return sum < 10 ;
    }
    private void applyRumorEffects(Animal sender,
                                   Animal target,
                                   RumorType rumor,
                                   boolean isTrue) {

        double base = 0d ;
        switch (rumor) {
            case LAZY :base= 6d; break ;
            case CORRUPT : base = 10d; break;
            case REBELLIOUS : base= 8d; break;
            case LIAR : base =7d; break;
        };

        FarmSystem system = Farm.system;

        double multiplier = getImmunityMultiplier(target, isTrue);

        double delta = base * multiplier;

        Type targetType = target.getType();

        Type governorType = Farm.governor != null ? Farm.governor.getType() : null;

        if (isTrue) {
            for(Animal animal : Farm.animals){
                animal.getOpinionToAnimal().replace(targetType, clamp(animal.getOpinionToAnimal().get(targetType)-delta)) ;
                if(Farm.system != null)
                    animal.getOpinionToSystem().replace(Farm.system, clamp(animal.getOpinionToSystem().get(Farm.system) + (base/2))) ;
            }

            if (governorType != null) {
                for(Animal animal : Farm.animals){
                    animal.getOpinionToAnimal().replace(targetType, clamp(animal.getOpinionToAnimal().get(targetType)+delta)) ;
                }
            }


        } else {


            Type senderType = sender.getType();

            for(Animal animal : Farm.animals){
                animal.getOpinionToAnimal().replace(senderType, clamp(animal.getOpinionToAnimal().get(senderType)-delta)) ;
                if(Farm.system!= null)
                    animal.getOpinionToSystem().replace(Farm.system, clamp(animal.getOpinionToSystem().get(Farm.system) - (base))) ;
            }


        }
    }
    private double getImmunityMultiplier(Animal target, boolean positiveEffect) {

        if (Farm.system == FarmSystem.DICTATORSHIP) {

            if (Farm.governor != null &&
                    target.getId() == Farm.governor.getId()) {
                return positiveEffect ? 1.5 : 0.5;
            }
        }

        if (Farm.system == FarmSystem.COMMUNISM) {

            if (target.getRole() == Role.WORKER) {
                return positiveEffect ? 1.5 : 0.5;
            }
        }

        return 1.0;
    }
    private double clamp(double x) {
        return Math.max(0, Math.min(100, x));
    }

    public Result chooseSheriff( String idStr) {
        Animal actor = Farm.getCurrentAnimal() ;

        if (Farm.governor == null || actor.getId() != Farm.governor.getId()) {
            return new Result(false, "Only the governor can appoint a sheriff.",true);
        }

        Animal target = getAnimalById(idStr);

        if (target == null || target.isDead()) {
            if(Farm.sheriff==null)
                return new Result(false, "Animal not found.",false);
            else return new Result(false, "Animal not found.",true);

        }

        if (Farm.sheriff != null) {
            Farm.sheriff.setRole(Role.WORKER);
        }

        target.setRole(Role.SHERIFF);
        Farm.sheriff = target;

        Farm.hasChosenSheriffToday = true;

        return new Result(
                true,
                "Sheriff chosen: ID=" + target.getId() +
                        ", Name=" + target.getName(),true
        );
    }
    public Result setTradeRate(String percentStr) {
        Animal actor = Farm.getCurrentAnimal() ;
        int percent;

        try {
            percent = Integer.parseInt(percentStr.trim());
        } catch (Exception e) {
            return new Result(false, "Rate number must be integer.",true);
        }

        if (percent < 0 || percent > 100) {
            return new Result(false, "Invalid percent value.",true);
        }
        if (actor != Farm.sheriff) {
            return new Result(false, "Only sheriff can set trade rate.",true);
        }

        Farm.tradeRate = percent;

        return new Result(true,
                "Trade rate set by sheriff: " + percent + "%",true);
    }
    public void distributeFood() {

        int totalWorkHours = 0;

        for (Animal a : Farm.animals) {
            int h = 0 ;
            if(a.getWorkHours().get(Farm.day)!= null)
                h = a.getWorkHours().get(Farm.day ) ;
            totalWorkHours += h;

        }

        if (totalWorkHours == 0) return;

        double rawFood = totalWorkHours * 0.2;

        double distributableFood =
                rawFood * (100 - Farm.tradeRate) / 100.0;

        double lostFood = rawFood - distributableFood;

        if (Farm.system == FarmSystem.COMMUNISM) {

            double share = distributableFood / Farm.animals.size();

            for (Animal a : Farm.animals) {
                a.setFullness(a.getFullness() + share);
            }
        }

        else if (Farm.system == FarmSystem.DEMOCRACY) {

            for (Animal a : Farm.animals) {

                int sum = 0;
                int h = 0 ;
                if(a.getWorkHours().get(Farm.day)!= null)
                    h = a.getWorkHours().get(Farm.day) ;
                sum += h;


                if (sum == 0) continue;

                double share =
                        distributableFood * sum / totalWorkHours;

                a.setFullness(a.getFullness() + share);
            }
        }

        else if (Farm.system == FarmSystem.DICTATORSHIP) {

            Animal gov = Farm.governor;
            if (gov == null) return;

            double governorBonus = distributableFood * 0.25;
            double remaining = distributableFood - governorBonus;

            double share = remaining / Farm.animals.size();

            for (Animal a : Farm.animals) {
                a.setFullness(a.getFullness() + share);
            }

            gov.setFullness(gov.getFullness() + governorBonus);

            if (Farm.tradeRate > 50 && Farm.sheriff != null) {

                double sheriffBonus = lostFood * 0.5;
                Farm.sheriff.setFullness(
                        Farm.sheriff.getFullness() + sheriffBonus
                );
            }
        }
    }
    public Result showRules() {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < Farm.rules.size(); i++) {

            Rule rule = Farm.rules.get(i);

            result.append(i + 1)
                    .append(". ")
                    .append(rule.getText());

            if (i != Farm.rules.size() - 1) {
                result.append("\n");
            }
        }

        return new Result(true, result.toString(),false);
    }
    private Rule getRuleByText(String text) {

        for (Rule rule : Farm.rules) {

            if (rule.getText().trim().equals(text.trim())) {
                return rule;
            }
        }

        return null;
    }
    private boolean democracyRuleVote(Rule rule) {

        int positiveVotes = countPositiveVotes(rule);

        return positiveVotes > Farm.animals.size() / 2;
    }
    private int countPositiveVotes(Rule rule) {

        int votes = 0;

        for (Animal animal : Farm.animals) {

            if (Farm.system == FarmSystem.COMMUNISM &&
                    animal.getRole() != Role.WORKER) {
                continue;
            }

            double currentSystemOpinion =
                    animal.getOpinionToSystem()
                            .get(Farm.system);

            double ruleSystemOpinion =
                    animal.getOpinionToSystem()
                            .get(rule.getSystem());

            if (currentSystemOpinion >= ruleSystemOpinion) {
                votes++;
            }
        }

        return votes;
    }
    private void updateOpinionsAfterRuleChange() {

        for (Animal animal : Farm.animals) {

            double oldOpinion =
                    animal.getOpinionToSystem()
                            .get(Farm.system);

            double newOpinion;

            if (oldOpinion > 30) {
                newOpinion = oldOpinion * 1.4;
            } else {
                newOpinion = oldOpinion * 0.8;
            }

            newOpinion = clamp(newOpinion);

            animal.getOpinionToSystem()
                    .put(Farm.system, newOpinion);
        }
    }
    public Result changeRule(

            String oldRuleText,
            String newRuleText
    ) {
        Animal actor = Farm.getCurrentAnimal() ;

        if (Farm.governor == null ||
                actor.getId() != Farm.governor.getId()) {

            return new Result(false,
                    "Only governor can change rules.",true);
        }

        Rule targetRule = getRuleByText(oldRuleText);

        if (targetRule == null) {
            return new Result(false,
                    "There is no such rule!",true);
        }

        boolean success = false;

        switch (Farm.system) {

            case DICTATORSHIP:
                success = true;
                break;

            case DEMOCRACY:
                success = democracyRuleVote(targetRule);
                break;

            case COMMUNISM:
                success = communismRuleVote(targetRule);
                break;
        }

        if (!success) {

            int voters = countPositiveVotes(targetRule);

            return new Result(
                    false,
                    "Rule didn't change. Just "
                            + voters +
                            " people voted for that.",true
            );
        }


        targetRule.setText(newRuleText);

        targetRule.setSystem(Farm.system);

        updateOpinionsAfterRuleChange();

        return new Result(
                true,
                "Rule successfully changed to: "
                        + newRuleText  ,true
        );
    }
    private boolean communismRuleVote(Rule rule) {

        int workers = 0;
        int positiveVotes = 0;

        for (Animal animal : Farm.animals) {

            if (animal.getRole() != Role.WORKER)
                continue;

            workers++;

            double currentSystemOpinion =
                    animal.getOpinionToSystem()
                            .get(Farm.system);

            double ruleSystemOpinion =
                    animal.getOpinionToSystem()
                            .get(rule.getSystem());

            if (currentSystemOpinion >= ruleSystemOpinion) {
                positiveVotes++;
            }
        }

        return positiveVotes > workers / 2;
    }
    public Result showGovernorsHistory() {

        if (Farm.governmentsHistory.isEmpty()) {
            return new Result(false, "No governors found." ,false);
        }

        StringBuilder result = new StringBuilder();

        result.append("------------------\n");
        result.append("Governments History\n");
        result.append("------------------\n");

        for (int i = 0; i < Farm.governmentsHistory.size(); i++) {

            GovernorRecord record =
                    Farm.governmentsHistory.get(i);

            result.append(
                    "ID=" +
                            record.getGovernor().getId()
                            + ", Name=" +
                            record.getGovernor().getName()
                            + ", Party=" +
                            record.getSystem()
                                    .name()
                                    .toLowerCase()
                            + ", Started Day=" +
                            record.getStartedDay()
            );

            if (i != Farm.governmentsHistory.size() - 1) {
                result.append("\n");
            }
        }

        return new Result(true, result.toString(),false);
    }
    private int countGovernorships(Animal animal) {

        int count = 0;

        for (GovernorRecord record :
                Farm.governmentsHistory) {

            if (record.getGovernor().getId() == animal.getId()) {
                count++;
            }
        }

        return count;
    }

    public Result rebel(String candidateName, String tong) {
        Animal starter = Farm.getCurrentAnimal() ;
        // worker check
        if (starter.getRole() != Role.WORKER) {
            return new Result(false,
                    "Only workers can start a rebellion.",true);
        }
        starter.setRebellious(true);

        // find same-name animals
        ArrayList<Animal> sameNameAnimals =
                new ArrayList<>();

        for (Animal animal : Farm.animals) {

            if (animal.isDead())
                continue;

            if (animal.getName().equals(candidateName)) {
                sameNameAnimals.add(animal);
            }
        }

        if (sameNameAnimals.isEmpty()) {
            return new Result(false,
                    "There is no animal with the suggested name.",true);
        }

        // tong validation
        FarmSystem suggestedSystem = null;

        switch (tong.trim()) {
            case "democracy":
                suggestedSystem = FarmSystem.DEMOCRACY;
                break;

            case "communism":
                suggestedSystem = FarmSystem.COMMUNISM;
                break;

            case "dictatorship":
                suggestedSystem = FarmSystem.DICTATORSHIP;
                break;

            default:
                return new Result(false,
                        "The suggested tong doesn't exist.",true);
        }

        // rebellion conditions
        if (starter.getFullness() >= 30 ||
                starter.getOpinionToSystem()
                        .get(Farm.system) >= 40) {

            return new Result(false,
                    "Rebellion cannot be started now.",true);
        }


        boolean onlyGovernor = true;

        for (Animal animal : sameNameAnimals) {

            if (animal != Farm.governor) {
                onlyGovernor = false;
                break;
            }
        }

        if (onlyGovernor) {
            return new Result(false,
                    "You cannot rebel in favor of the current governor.",true);
        }

        // valid candidates
        ArrayList<Animal> candidates =
                new ArrayList<>();

        for (Animal animal : sameNameAnimals) {

            if (animal.getId() == Farm.governor.getId())
                continue;

            double candidateTongOpinion =
                    animal.getOpinionToSystem()
                            .get(suggestedSystem);

            double starterOpinionToType =
                    starter.getOpinionToAnimal()
                            .get(animal.getType());

            if (candidateTongOpinion >= 50 &&
                    starterOpinionToType >= 50) {

                candidates.add(animal);
            }
        }

        if (candidates.isEmpty()) {
            return new Result(false,
                    "No valid candidate found for rebellion.",true);
        }

        // supporters
        ArrayList<Animal> workers =
                new ArrayList<>();

        ArrayList<Animal> supporters =
                new ArrayList<>();

        for (Animal animal : Farm.animals) {

            if (animal.isDead())
                continue;

            if (animal.getRole() == Role.WORKER) {

                workers.add(animal);

                if (animal.getFullness() < 50 &&
                        animal.getOpinionToSystem()
                                .get(Farm.system) < 30) {

                    supporters.add(animal);
                }
            }
        }

        if (supporters.size() <= workers.size() / 2) {

            return new Result(
                    false,
                    "[ REBELLION FAILED ]\n" +
                            "Not enough workers support the rebellion." , true
            );
        }

        HashMap<Animal, Integer> votes =
                new HashMap<>();

        for (Animal candidate : candidates) {
            votes.put(candidate, 0);
        }

        for (Animal voter : supporters) {

            Animal bestCandidate = null;
            double bestPopularity = -1;

            for (Animal candidate : candidates) {

                double popularity =
                        voter.getOpinionToSystem()
                                .get(suggestedSystem)
                                *
                                voter.getOpinionToAnimal()
                                        .get(candidate.getType());

                if (bestCandidate == null ||
                        popularity > bestPopularity) {

                    bestPopularity = popularity;
                    bestCandidate = candidate;
                }

                else if (popularity == bestPopularity) {

                    if (bestCandidate.isRebellious()
                            && !candidate.isRebellious()) {

                        bestCandidate = candidate;
                    }

                    // smaller id
                    else if (
                            bestCandidate.isRebellious()
                                    ==
                                    candidate.isRebellious()

                                    &&

                                    candidate.getId()
                                            <
                                            bestCandidate.getId()
                    ) {

                        bestCandidate = candidate;
                    }
                }
            }

            votes.put(
                    bestCandidate,
                    votes.get(bestCandidate) + 1
            );
        }

        // winner
        Animal winner = null;
        int maxVotes = -1;

        for (Animal candidate : candidates) {

            int currentVotes = votes.get(candidate);

            if (winner == null ||
                    currentVotes > maxVotes) {

                winner = candidate;
                maxVotes = currentVotes;
            }

            else if (currentVotes == maxVotes) {
                // less rebellion history
                if (winner.isRebellious()
                        && !candidate.isRebellious()) {

                    winner = candidate;
                }

                // smaller id
                else if (
                        winner.isRebellious()
                                ==
                                candidate.isRebellious()

                                &&

                                candidate.getId()
                                        <
                                        winner.getId()
                ) {

                    winner = candidate;
                }
            }
        }

        // old governor & sheriff become workers

        if (Farm.governor != null) {
            Farm.governor.setRole(Role.WORKER);
        }

        if (Farm.sheriff != null) {
            Farm.sheriff.setRole(Role.WORKER);
        }

        // new governor
        winner.setRole(Role.GOVERNOR);

        Farm.governor = winner;
        Farm.sheriff = null;

        Farm.system = suggestedSystem;

        Farm.governmentsHistory.add(
                new GovernorRecord(
                        winner,
                        Farm.system,
                        Farm.day
                )
        );

        // output
        StringBuilder result =
                new StringBuilder();

        result.append(
                "================================\n" +
                        "    REBELLION IN PROGRESS\n" +
                        "================================\n\n"
        );

        result.append("Candidates:\n");

        for (Animal candidate : candidates) {

            result.append(
                    "  • ID: " + candidate.getId()
                            + "  | "
                            + candidate.getName()
                            + "  | Governorships: "
                            + countGovernorships(candidate)
                            + "\n"
            );
        }

        result.append(
                "\n--------------------------------\n" +
                        "         VOTING RESULTS\n" +
                        "--------------------------------\n"
        );

        for (Animal candidate : candidates) {

            result.append(
                    "  "
                            + candidate.getName()
                            + " (ID: "
                            + candidate.getId()
                            + ") ......... "
                            + votes.get(candidate)
                            + " votes\n"
            );
        }

        result.append(
                "\n================================\n" +
                        "   REBELLION SUCCEEDED!\n" +
                        "================================\n" +
                        "  New Governor: "
                        + winner.getName()
                        + " (ID: "
                        + winner.getId()
                        + ")\n" +

                        "  New Political System: "
                        + tong
                        + "\n" +

                        "================================"
        );

        return new Result(true, result.toString() , true);
    }
}
