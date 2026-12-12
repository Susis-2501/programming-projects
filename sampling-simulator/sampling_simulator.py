import random
import sys
import time

keepRunning = True
wrongType = False
trialsRan = []
trialCounter = 0
bigOutlierDistance = 0
successesList = []
ranOnce = False

def checkForValidInput(initialStatement, errorStatement):
    errorFlag = False
    try:
        userInput = int(input(initialStatement))
        while userInput <= 0:
            userInput = int(input(errorStatement))
    except ValueError:
        while not errorFlag:
            try:
                userInput = int(input("You entered the wrong data type, please enter an Integer. (Example: 1,2,3): "))
                while userInput <= 0:
                    userInput = int(input(errorStatement))
            except ValueError:
                continue
            errorFlag = True
    return userInput
    
def printTrialSummary(trialData, checker, i):
    i += 1
    if not checker:
        print("The size of the population was: " + str(trialsRan[0]))
        print("The proportion of the population that was afflicted by the certain condition was: " + str(trialsRan[1]))
        print("The size of the samples was: " + str(trialsRan[2]))
        print("The amount of trials ran was: " + str(trialsRan[3]))
        if trialsRan[4]:
            print("The trial had replaceability")
        else:
            print("The trial didn't have replaceability")
        print("The mean of successes in the trials was: " + str(trialsRan[5]))
        print("The standard deviation was: " + str(trialsRan[6]))
        print("The variance was " + str(trialsRan[7]))
        print("The biggest outlier was: " + str(trialsRan[8]) + " units away from the mean at: " + str(trialsRan[9]))
    else:
        print("The size of the population was: " + str(trialsRan[0+(10*(i-1))]))
        print("The proportion of the population that was afflicted by the certain condition was: " + str(trialsRan[1+(10*(i-1))]))
        print("The size of the samples was: " + str(trialsRan[2+(10*(i-1))]))
        print("The amount of trials ran was: " + str(trialsRan[3+(10*(i-1))]))
        if trialsRan[4+(10*(i-1))]:
            print("The trial had replaceability")
        else:
            print("The trial didn't have replaceability")
        print("The mean of successes in the trials was: " + str(trialsRan[5+(10*(i-1))]))
        print("The standard deviation was: " + str(trialsRan[6+(10*(i-1))]))
        print("The variance was " + str(trialsRan[7+(10*(i-1))]))
        print("The biggest outlier was: " + str(trialsRan[8+(10*(i-1))]) + " units away from the mean at: " + str(trialsRan[9+(10*(i-1))]))

#Made with AI assistance
def progress_bar(current, total):
    bar_length=40
    percent = current / total
    filled = int(bar_length * percent)
    bar = "█" * filled + "-" * (bar_length - filled)
    sys.stdout.write(f"\rProgress: |{bar}| {int(percent * 100)}%")
    sys.stdout.flush()
#Made with AI assistance

def createPopulus(percentTrue, populusSize):
    trueCases = round(percentTrue*populusSize)
    falseCases = populusSize - trueCases
    populus = []
    for i in range (trueCases):
        populus.append(True)
    for i in range (falseCases):
        populus.append(False)
    return populus
    
def drawSample(populus, sampleSize, replacement):
    drawnSample = []
    nonReplacementPopulus = []
    nonReplacementPopulus.extend(populus)
    if replacement:
        for i in range (sampleSize):
            rand = random.randint(1, len(populus)) - 1
            drawnSample.append(populus[rand])
    else:
        for i in range (sampleSize):
            rand = random.randint(1, len(nonReplacementPopulus)) - 1
            drawnSample.append(nonReplacementPopulus[rand])
            nonReplacementPopulus.remove(nonReplacementPopulus[rand])
    return drawnSample
    
def tallySuccesses(sample):
    success = 0
    for i in range (len(sample)):
        if sample[i]:
            success += 1
    return success
   
def calcMean(successList):
    totalSuccesses = 0
    for i in range (len(successList)):
        totalSuccesses += successList[i]
    meanSuccesses = totalSuccesses/len(successList)
    return meanSuccesses

def calcStandardDeviation(successList, mean):
    SquaredDevitatedValues = []
    valueStorer = 0
    sqaredDeviatedValue = 0
    variance = 0
    standardDeviation = 0
    for i in range (len(successList)):
        valueStorer = (successList[i]-mean)**2
        SquaredDevitatedValues.append(valueStorer)
    valueStorer = 0
    for i in range (len(SquaredDevitatedValues)):
        valueStorer += SquaredDevitatedValues[i]
    variance = valueStorer/len(SquaredDevitatedValues)
    standardDeviation = variance**0.5
    return standardDeviation
    
def findBiggestOutlier(talliedSuccesses, mean):
    outlier = 0
    valueStorer = 0
    sign = 0
    for i in range (len(talliedSuccesses)):
        valueStorer = abs(talliedSuccesses[i] - mean)
        if valueStorer > outlier:
            if talliedSuccesses[i] > mean:
                outlier = valueStorer
                sign = 1
            else:
                outlier = valueStorer
                sign = -1
    return outlier*sign
    
while keepRunning:
    bigOutlierDistance = 0
    if not ranOnce:
        print("Hello User! This program can be used to calculate large sample statistics for binomial distributions (and small ones of course!).")
        print("Just enter the following parameters and we'll tally your data right up!:")
        print("/~--------------~--------------~--------------~--------------~--------------~--------------~--------------~--------------~--------------~--------------/")
        print("Trial 1: ")
        ranOnce = True
    else:
        print("/~--------------~--------------~--------------~--------------~--------------~--------------~--------------~--------------~--------------~--------------/")
        print("Trial " + str(trialCounter+1) + ": ")
    
    populationSize = checkForValidInput("Please enter the population size! (Make sure to use an Integer): ", "Your population can't have less than 1 person! Please enter an Integer that's at least 1!: ")
    try:
        populationPercent = float(input("Please enter the percent of the population for which the condition is true! (Make sure to enter it as a decimal! (Example: 30% would be 0.3)): "))
        while populationPercent > 1:
            populationPercent = float(input("A population cannot have more than 100% of their people have a certain condition! Please enter another percentage! (Remember that 100% = 1 and 10% = 0.1): "))
        while populationPercent < 0:
            populationPercent = float(input("Percentages can't be negative! Please enter a proper percentage! (Remember that 100% = 1 and 10% = 0.1): "))
    except ValueError:
        while not wrongType:
            try:
                populationPercent = float(input("You entered the wrong type of data! Please remember to enter a float! (Examples: 0.1, 0.9, you can also enter 1, although that would make this program kind of pointless): "))
                while populationPercent > 1:
                    populationPercent = float(input("A population cannot have more than 100% of their people have a certain condition! Please enter another percentage! (Remember that 100% = 1 and 10% = 0.1): "))
                while populationPercent < 0:
                    populationPercent = float(input("Percentages can't be negative! Please enter a proper percentage! (Remember that 100% = 1 and 10% = 0.1): "))
            except ValueError:
                continue
            wrongType = True
    wrongType = False
    sampleSizer = checkForValidInput("Please enter the size of the samples you would like to draw! (Make sure to use an Integer): ", "You can't run a simulation if it has a sample size of 0 or less! Please make sure to enter an Integer that's at least 1!: ")
    numTrials = checkForValidInput("Please enter the number of trials you would like to run! (Make sure to use an Integer): ", "You can't run a simulation if it has 0 or less trials! Please make sure to enter an Integer that's at least 1!: ")
    try:
        replaceability = int(input("Please enter whether you would like replacement in your trials! (1 = Yes / 2 = No): "))
        while replaceability <= 0:
            replaceability = int(input("Please enter either 1 or 2 to decide on replaceability! (1 = Yes / 2 = No): "))
        while replaceability > 2:
            replaceability = int(input("Please enter either 1 or 2 to decide on replaceability! (1 = Yes / 2 = No): "))
    except ValueError:
        while not wrongType:
            try:
                replaceability = int(input("You entered the wrong data type, please enter an Integer between 1 and 2 to decide on replaceability. (1 = Yes / 2 = No): "))
                while replaceability <= 0:
                    replaceability = int(input("Please enter either 1 or 2 to decide on replaceability! (1 = Yes / 2 = No): "))
                while replaceability > 2:
                    replaceability = int(input("Please enter either 1 or 2 to decide on replaceability! (1 = Yes / 2 = No): "))
            except ValueError:
                continue
            wrongType = True
    wrongType = False

    if replaceability == 1:
        replaceability = True
    else:
        replaceability = False
    
    populi = createPopulus(populationPercent, populationSize)
    successesList.clear()
    if sampleSizer > populationSize and not replaceability:
            print("Your population is smaller than your sample size, so it would be impossible to run a simulation without replacement!")
            print("We won't change any of the other parameters you set but we have to make the trials replace or we won't be able to run them!")
            replaceability = True
    for i in range (numTrials):
        drawnSample = drawSample(populi, sampleSizer, replaceability)
        successAmount = tallySuccesses(drawnSample)
        successesList.append(successAmount)
        #Made with AI Assistance
        if i % max(1, numTrials // 100) == 0 or i == numTrials - 1:
            progress_bar(i + 1, numTrials)
        #Made with AI Assistance
    print()
    
    dataMean = calcMean(successesList)
    standardDeviation = calcStandardDeviation(successesList, dataMean)
    variance = standardDeviation**2
    bigOutlierPoint = int(findBiggestOutlier(successesList, dataMean) + dataMean)
    bigOutlierDistance = abs(findBiggestOutlier(successesList, dataMean))

    print("After running the trials these were the results: ")
    print("Mean: " + str(dataMean))
    print("Standard Deviation: " + str(standardDeviation))
    print("Variance: " + str(variance))
    print("Your biggest outlier was: " + str(bigOutlierDistance) + " units away from the mean at: " + str(bigOutlierPoint))
    trialsRan.append(populationSize)
    trialsRan.append(populationPercent)
    trialsRan.append(sampleSizer)
    trialsRan.append(numTrials)
    trialsRan.append(replaceability)
    trialsRan.append(dataMean)
    trialsRan.append(standardDeviation)
    trialsRan.append(variance)
    trialsRan.append(bigOutlierDistance)
    trialsRan.append(bigOutlierPoint)
    trialCounter += 1
    
    
    try:
        continueRunning = int(input("Please enter whether you would like to run another trial! (1 = Yes / 2 = No): "))
        while continueRunning <= 0:
            continueRunning = int(input("Please enter either 1 or 2 to decide whether you would like to run another trial! (1 = Yes / 2 = No): "))
        while continueRunning > 2:
            continueRunning = int(input("Please enter either 1 or 2 to decide on whether you would like to run another trial! (1 = Yes / 2 = No): "))
    except ValueError:
        while not wrongType:
            try:
                continueRunning = int(input("You entered the wrong data type, please enter an Integer between 1 and 2 to decide on whether you would like to run another trial. (1 = Yes / 2 = No): "))
                while continueRunning <= 0:
                    continueRunning = int(input("Please enter either 1 or 2 to decide on whether you would like to run another trial! (1 = Yes / 2 = No): "))
                while continueRunning > 2:
                    continueRunning = int(input("Please enter either 1 or 2 to decide on whether you would like to run another trial! (1 = Yes / 2 = No): "))
            except ValueError:
                continue
            wrongType = True
    wrongType = False
    if continueRunning == 1:
        continue
    else:
        keepRunning = False

if trialCounter == 1:    
    print("You ran a total of 1 trial!")
else:
    print("You ran a total of " + str(trialCounter) + " trials!")
for i in range (trialCounter):
    print("/~--------------~--------------~--------------~--------------~--------------~--------------~--------------~--------------~--------------~--------------/")
    print("For trial " + str(i+1) + ": ")
    if i >= 1:
        printTrialSummary(trialsRan, True, i)
    else:
        printTrialSummary(trialsRan, False, i)
print("Thank you for using this code! :)")
